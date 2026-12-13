/**
 * 
 */

$("#knowledge-graph-li").addClass("active-page");
$("#knowledge-graph-a").addClass("active");

$(document)
	.ready(
			function() {
				
				
				$.ajax({
				url : "https://rissplat.dingdang.tech:7687/",
				type : "get",
				dataType : "text",
				headers:{
					"Access-Control-Allow-Origin" :"*"
				},
				error : function() {
					console.log("preAjax-失败");
					draw();
				},
				success : function(data) {
					console.log("preAjax-成功"+data);
					draw();
				}
			});
				
				
			});

var edgeFontSize = 20;
        let neoViz;
        var config;
        let CVEInfos = {};
        var CVEInfoHtml = '';
        let adjacentNodesForSearch = [];
        let needCompleteHelp = false;

        function sleep(time) {
            return new Promise((resolve) => setTimeout(resolve, time));
        }

        /*
         * 在没有新查询（初次渲染）的情况下快速重置图谱，重新显示所有节点和边
         */
        function resetNeoviz() {
            let edges = neoViz.edges.get();
            let nodes = neoViz.nodes.get();

            neoViz.edges.updateOnly(edges.map(edge => ({
                ...edge,
                hidden: false
            })));

            neoViz.nodes.updateOnly(nodes.map(node => ({
                ...node,
                hidden: false
            })));
            return { "edges": edges, "nodes": nodes };
        }

        /*
         * 更新页面节点信息陈列
         */
        function myShowNodeInfo(currentNodeID, adjacentEdges) {
            CVEInfoHtml = '';
            let adjacentNodes = [];
            let tempCVEInfos = {};
            // 放入当前点击的节点ID和其属性
            adjacentNodes.push(currentNodeID);
            CVEInfos = { ...neoViz.nodes.get(currentNodeID).raw.properties };
            // 遍历邻接边，放入其他节点ID和其属性
            adjacentEdges.forEach(e => {
                adjacentNodes.push(neoViz.edges.get(e).to);
                tempCVEInfos = { ...neoViz.nodes.get(neoViz.edges.get(e).to).raw.properties };
                CVEInfos = {
                    ...CVEInfos,
                    ...tempCVEInfos
                }
            });
            // 更新信息陈列
            $.each(CVEInfos, function (key, value) {
                CVEInfoHtml += `
                <div class="d-flex align-items-center m-b-sm">
                                        <i class="material-icons text-primary">radio_button_unchecked</i>
                                        <div class="file-manager-group-info flex-fill">
                                            <a href="#" class="file-manager-group-title">${value}</a>
                                            <span class="file-manager-group-about">${key}</span>
                                        </div>
                                    </div>`;
            });
            $("#CVEInfoShow").html(CVEInfoHtml);
            $("#CVEInfoShow").show();
        }

        /*
         * 创建neoViz实例后绑定事件监听
         */
        async function addNodeClickHandler() {
            var timer = null;
            neoViz.registerOnEvent('completed', (e) => {
                // 防止连续查询有多个定时器
                if (timer != null) {
                    console.log('Completed Timer Clear');
                    clearTimeout(timer);
                }
                // 防止图谱长时间不停止
                timer = setTimeout(() => {
                    console.log("CompletedListener->stabilize 10s later");
                    timer = null;
                    neoViz.stabilize();
                }, 10000);

                console.log('EventListener---->completed', e);

                /*20220418 CVE相关信息文本陈列 点击节点需要重新查询再渲染时在'completed'事件中处理 START*/
                // 涉及到重新查询的信息陈列时，原生selectNode事件返回的邻接边还是旧的，需要在此处理
                if (needCompleteHelp && adjacentNodesForSearch.length != 0) {
                    let CVEShowObj = { ...adjacentNodesForSearch[0]._fields[1].properties };
                    let tempArr = {};
                    adjacentNodesForSearch.forEach(element => {
                        CVEShowObj = {
                            ...CVEShowObj,
                            ...element._fields[0].properties
                        }
                    });
                    CVEInfoHtml = '';
                    $.each(CVEShowObj, function (key, value) {
                        CVEInfoHtml += `
                <div class="d-flex align-items-center m-b-sm">
                                        <i class="material-icons text-primary">radio_button_unchecked</i>
                                        <div class="file-manager-group-info flex-fill">
                                            <a href="#" class="file-manager-group-title">${value}</a>
                                            <span class="file-manager-group-about">${key}</span>
                                        </div>
                                    </div>`;
                    });
                    $("#CVEInfoShow").html(CVEInfoHtml);
                    needCompleteHelp = false;
                    adjacentNodesForSearch = [];
                    console.log('completed中更新陈列数据并把needCompleteHelp置false, adjacentNodesForSearch置空');
                }
                /*20220418 CVE相关信息文本陈列 点击节点需要重新查询再渲染时在'completed'事件中处理 END*/
            });

            neoViz.registerOnEvent('error', (e) => {
                console.log('EventListener---->error');
                console.log(e);
            });

            // 绑定vis-network原生'selectNode'事件监听，便于获取点击的节点和有关联的边
            while (true) {
                if (neoViz.network) {
                    neoViz.network.on('selectNode', function (properties) {

                        // 如果没有自定义查询，可以快速在原始渲染中找到相关点和边
                        if (requery == false) {
                            // 更新信息陈列
                            myShowNodeInfo(properties.nodes[0], properties.edges);
                            // 每次点击重置所有节点和边的显示情况
                            var { edges, nodes } = resetNeoviz();

                            let edgeIDArr = [];
                            let edgeFromArr = [];
                            let edgeToArr = [];
                            let adjacentNodes = [];

                            edges.forEach(e => {
                                edgeIDArr.push(e.id);
                                edgeFromArr.push(e.from);
                                edgeToArr.push(e.to);
                            });
                            // 先放入鼠标点击的当前节点
                            adjacentNodes.push(properties.nodes[0]);

                            // 目前没找到确定该节点是起点还是终点的方法，如果点击的点是起点就去找终点，如果是终点就去找起点
                            for (let index = 0; index < edgeFromArr.length; index++) {
                                if (properties.nodes[0] == edgeFromArr[index]) {
                                    adjacentNodes.push(edgeToArr[index]);
                                }
                            }

                            for (let index = 0; index < edgeToArr.length; index++) {
                                if (properties.nodes[0] == edgeToArr[index]) {
                                    adjacentNodes.push(edgeFromArr[index]);
                                }
                            }

                            // 保留当前点击的点及其相关的点和边，其余的暂时隐藏
                            neoViz.nodes.updateOnly(nodes.filter(item => adjacentNodes.indexOf(item.id) == -1).map(node => ({
                                ...node,
                                hidden: true
                            })))
                        }
                        // 如果有自定义查询，就根据所点击的CVE或CWE重新查询（为保证性能，点击抽取的关键词不做查询）
                        else {
                            var nodeInfo = neoViz.nodes.get(properties.nodes[0]);
                            var { CVE_ID, CWE_ID } = nodeInfo.raw.properties;

                            if (CWE_ID) {
                                myShowNodeInfo(properties.nodes[0], properties.edges);
                                needCompleteHelp = false;
                                var cypher = `MATCH (n:NEW_DCYD)-[r]->(m) WHERE  m.CWE_ID="${CWE_ID}" or n.CVE_ID="${CVE_ID}" RETURN * LIMIT 100`;
                                neoViz.renderWithCypher(cypher);
                            } else if (CVE_ID) {
                                needCompleteHelp = true;
                                var cypher = `MATCH (n:NEW_DCYD)-[r]->(m) WHERE  m.CWE_ID="${CWE_ID}" or n.CVE_ID="${CVE_ID}" RETURN * LIMIT 100`;
                                adjacentNodesForSearch = neoViz.renderWithCypher(cypher);
                            } else {
                                myShowNodeInfo(properties.nodes[0], properties.edges);
                                // console.log('not CWE or CVE');
                            }
                        }
                    });

                    neoViz.network.on('dragEnd', function (properties) {
                        // 防止连续查询有多个定时器
                        if (timer != null) {
                            console.log('DragEnd Timer Clear');
                            clearTimeout(timer);
                        }
                        // 防止图谱长时间不停止
                        timer = setTimeout(() => {
                            console.log("DragEndListener->stabilize 10s later");
                            timer = null;
                            neoViz.stabilize();
                        }, 10000);
                    });
                    break;
                } else {
                    console.log("neoViz初始化中");
                    await sleep(200);
                }
            }
        }

        async function draw() {
            // bolt://localhost:7687    //本地
            config = {
                containerId: "viz",
                neo4j: {
                    serverUrl: "bolt://localhost:7687",
                    serverUser: "neo4j",
                    serverPassword: "REPLACE_WITH_NEO4J_PASSWORD",
                },
                visConfig: {
                    nodes: {
                        shape: 'dot',
                        size: 10
                    },
                    edges: {
                        arrows: {
                            to: { enabled: false }
                        },
                        selectionWidth: 3,  //边选中时的宽度
                        color: {
                            color: "#bcd9f8",
                            highlight: "#bac295",
                        },
                    },
                    physics: {
                        barnesHut: {
                            theta: 2,
                            gravitationalConstant: -10000,
                            centralGravity: 0.3,

                            springLength: 10,
                            springConstant: 0.04,
                            damping: 0.8,
                            avoidOverlap: 0.6
                        },
                        solver: "barnesHut",
                        timestep: 0.15,
                        minVelocity: 0.01
                    },
                },
                labels: {
                    NEW_DCYD: {
                        label: "CWE_ID",
                        [NeoVis.NEOVIS_ADVANCED_CONFIG]: {
                            static: {
                                color: {
                                    border: "#ffffff",
                                    background: "#ffffff",
                                    highlight: {
                                        border: "#ffffff",  //Node选中时边框颜色
                                        background: "#000000"   //Node选中时内部颜色
                                    }
                                },
                                shape: "dot",
                                size: 50,
                                borderWidth: "1",
                                font: {
                                    "background": "none",
                                    "strokeWidth": "0",
                                    "size": 30,     //Node内部字号
                                    "color": "#fefbe8"
                                }
                            },
                            function: {
                                color: {
                                    background: (node) => node.properties.CVE_ID ? "#ff4857" : node.properties.CWE_ID ? "#2269f5" : node.properties.PUBLISH_DATE ? "#f7ce46" : "#4bad48",
                                },     //根据节点属性动态设置节点颜色（箭头函数里面可以调用log看具体节点的属性）
                                title: (node) => NeoVis.objectToTitleString(node, ["CVE_ID", "YEAR", "CWE_ID", "CAUSE", "LOCATION", "VERSION", "ATTACKER", "CONSEQUENCE", "OPERATION"])     //鼠标悬停时的node信息弹窗
                            }
                        }
                    }
                },
                relationships: {
                },
                initialCypher: "MATCH (n:NEW_DCYD)-[r]->(m) WHERE n.YEAR >= '2022' RETURN *"
            };

            neoViz = new NeoVis.default(config);
            neoViz.render();

            await addNodeClickHandler();
        }
        
        
        
        
        var requery = false;

    $("#stabilize").click(function () {
        neoViz.stabilize();
    })

    $("#reset").click(function () {
        // 重置图谱时清空信息陈列
        $("#CVEInfoShow").html('');
        // renderWithCypher数据量大时过于卡顿（等作者反馈），通过刷新页面暂时解决卡顿问题
        if (requery) {
            location.reload();
            requery = false;
        } else {
            resetNeoviz();
        }
    })

    $("#mySearch").click(async function () {
        var keyword = $("#keyword").val();
        keyword = keyword.trim().toUpperCase();

        // 每次点击重置所有节点和边的显示情况
        var { edges, nodes } = resetNeoviz();

        let edgeIDArr = [];
        let edgeFromArr = [];
        let edgeToArr = [];
        let adjacentNodes = [];

        let nodeId = [];
        var isExist = false;    // 搜索节点在初始渲染集中是否存在
        var isLegalQuery = keyword.includes("CVE") || keyword.includes("CWE");

        // 遍历nodes，搜索和关键词相关的nodeID，考虑到可能搜索到多个相关node所以使用了数组存放
        if (isLegalQuery) {
            nodes.forEach(e => {
                if ($("#strict_query").is(":checked")) {
                    if (e.raw.properties.CVE_ID && e.raw.properties.CVE_ID == keyword) {
                        nodeId.push(e.raw.identity);
                        adjacentNodes.push(e.raw.identity);     // 先放入和搜索相关的节点，后面再找邻居
                        isExist = true;
                        console.log("初始渲染中已找到(严格)");
                    }
                } else {
                    if (e.raw.properties.CVE_ID && e.raw.properties.CVE_ID.includes(keyword)) {
                        nodeId.push(e.raw.identity);
                        adjacentNodes.push(e.raw.identity);     // 先放入和搜索相关的节点，后面再找邻居
                        isExist = true;
                        console.log("初始渲染中已找到(模糊)");
                    }
                }
            })
        }

        if (isExist == true && isLegalQuery) {
            edges.forEach(e => {
                edgeIDArr.push(e.id);
                edgeFromArr.push(e.from);
                edgeToArr.push(e.to);
            });

            // 目前没找到确定该节点是起点还是终点的方法，如果点击的点是起点就去找终点，如果是终点就去找起点
            for (let index = 0; index < edgeFromArr.length; index++) {
                if (nodeId.indexOf(edgeFromArr[index]) > -1) {
                    adjacentNodes.push(edgeToArr[index]);
                }
            }

            for (let index = 0; index < edgeToArr.length; index++) {
                if (nodeId.indexOf(edgeToArr[index]) > -1) {
                    adjacentNodes.push(edgeFromArr[index]);
                }
            }

            neoViz.nodes.updateOnly(nodes.filter(item => adjacentNodes.indexOf(item.id) == -1).map(node => ({
                ...node,
                hidden: true
            })))
        } else if (isExist == false && isLegalQuery) {
            requery = true;

            if ($("#strict_query").is(":checked")) {
                needCompleteHelp = true;
                console.log("初始渲染中未找到，重新查询(严格)");
                var cypher = `MATCH (n:NEW_DCYD)-[r]->(m) WHERE m.CWE_ID="${keyword}" or n.CVE_ID="${keyword}" RETURN * LIMIT 100`;
            } else {
                needCompleteHelp = false;
                // 模糊查询不做信息陈列
                $("#CVEInfoShow").html('');
                console.log("初始渲染中未找到，重新查询(模糊)");
                if (keyword.includes("CWE")) {
                    var cypher = `MATCH (n:NEW_DCYD) WHERE n.CWE_ID=~".*${keyword}.*" RETURN * LIMIT 300`;
                } else if (keyword.includes("CVE")) {
                    var cypher = `MATCH (n:NEW_DCYD) WHERE n.CVE_ID=~".*${keyword}.*" RETURN * LIMIT 300`;
                }
            }

            if (config.visConfig.physics.barnesHut.theta != 0.5) {
                neoViz.clearNetwork();
                config.visConfig.physics.barnesHut.theta = 0.5;
                config.initialCypher = cypher;
                neoViz = new NeoVis.default(config);
                // 搜索CWE不做信息陈列
                if (keyword.includes('CWE')) {
                    neoViz.render();
                } else {
                    adjacentNodesForSearch = neoViz.render();
                }
                await addNodeClickHandler();
                console.log("theta变更为0.5");
            } else {
                // 搜索CWE不做信息陈列
                if (keyword.includes('CWE')) {
                    $("#CVEInfoShow").html('');
                    neoViz.renderWithCypher(cypher);
                } else {
                    adjacentNodesForSearch = neoViz.renderWithCypher(cypher);
                }
            }
        } else {
            alert('请按照规定格式查询');
            console.log("非法查询");
        }
    })