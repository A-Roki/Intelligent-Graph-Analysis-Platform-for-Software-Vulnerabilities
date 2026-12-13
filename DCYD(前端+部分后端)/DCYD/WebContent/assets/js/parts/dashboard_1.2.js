/**
 * 
 */

$("#dashboard-li").addClass("active-page");
$("#dashboard-a").addClass("active");

function generateMonthsArray() {
  // 获取当前日期
  const currentDate = new Date();
  
  // 获取上个月的日期（通过将当前日期的天设置为0）
  const lastMonthDate = new Date(currentDate.getFullYear(), currentDate.getMonth(), 0);
  
  // 初始化月份数组
  const monthsArray = [];
  
  // 循环生成过去9个月的月份字符串
  for (let i = 8; i >= 0; i--) {
    // 计算每个月的日期
    const date = new Date(lastMonthDate.getFullYear(), lastMonthDate.getMonth() - i, 1);
    // 生成格式化的年月字符串并添加到数组
    monthsArray.push(`${date.getFullYear()}年${date.getMonth() + 1}月`);
  }
  
  return monthsArray;
}

$(document)
	.ready(
			function() {
				
var options1 = {
    chart: {
        height: 350,
        type: 'bar',
        toolbar: {
          show: false
        }
    },
    plotOptions: {
        bar: {
            horizontal: false,
            columnWidth: '55%',
            endingShape: 'rounded',
            borderRadius: 10
        },
    },
    dataLabels: {
        enabled: false
    },
    stroke: {
        show: true,
        width: 2,
        colors: ['transparent']
    },
    series: [{
        name: '信息更新',
        data: [30, 21, 66, 43, 54, 25, 60, 30, 26]
    }, {
        name: '一般漏洞',
        data: [42, 60, 122, 84, 75, 110, 99, 115, 89],
        color: '#4bad48'
    }, {
        name: '高危漏洞',
        data: [10, 20, 18, 8, 2, 9, 19, 6, 9],
        color: '#ff4857'
    }],
    xaxis: {
        categories: generateMonthsArray(),
        labels: {
            style: {
                colors: 'rgba(94, 96, 110, .5)'
            }
        }
    },
    yaxis: {
        title: {
            text: '数量'
        }
    },
    fill: {
        opacity: 1

    },
    tooltip: {
        y: {
            formatter: function (val) {
                return val + "个"
            }
        }
    },
    grid: {
        borderColor: '#e2e6e9',
        strokeDashArray: 4
    }
}
  var chart1 = new ApexCharts(
    document.querySelector("#apex-earnings"),
    options1
  );

  chart1.render();
				
			});
			
			
