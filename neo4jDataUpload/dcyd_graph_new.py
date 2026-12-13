import csv
from py2neo import Graph, Node, Relationship, NodeMatcher

if __name__ == '__main__':
    # 账号密码改为自己的即可
    g = Graph('http://localhost:7474', user='neo4j', password='CHANGE_ME')
    with open('dcyd_new.csv', 'r', encoding='utf-8') as f:
        reader = csv.reader(f)
        i = 0
        for item in reader:
            if reader.line_num == 1:
                continue
            print("当前行数:", reader.line_num, item[0].split('-')[1])
            cve_node = Node("NEW_DCYD", CVE_ID=item[0])
            cve_node['YEAR'] = item[0].split('-')[1]
            cwe_node = Node("NEW_DCYD", CWE_ID=item[1])
            cause_node = Node("NEW_DCYD", CAUSE=item[2] if item[2] != "" else "NULL")
            location_node = Node("NEW_DCYD", LOCATION=item[4] if item[4] != "" else "NULL")
            version_node = Node("NEW_DCYD", VERSION=item[5] if item[5] != "" else "NULL")
            attacker_node = Node("NEW_DCYD", ATTACKER=item[6] if item[6] != "" else "NULL")
            consequence_node = Node("NEW_DCYD", CONSEQUENCE=item[7] if item[7] != "" else "NULL")
            operation_node = Node("NEW_DCYD", OPERATION=item[8] if item[8] != "" else "NULL")

            cwe_relation = Relationship(cve_node, "CWE_NUMBER", cwe_node)
            cause_relation = Relationship(cve_node, "CAUSE", cause_node)
            location_relation = Relationship(cve_node, "LOCATION", location_node)
            version_relation = Relationship(cve_node, "VERSION", version_node)
            attacker_relation = Relationship(cve_node, "ATTACKER", attacker_node)
            consequence_relation = Relationship(cve_node, "CONSEQUENCE", consequence_node)
            operation_relation = Relationship(cve_node, "OPERATION", operation_node)
            #
            g.merge(cve_node, "NEW_DCYD", "CVE_ID")
            g.merge(cwe_node, "NEW_DCYD", "CWE_ID")
            g.merge(cause_node, "NEW_DCYD", "CAUSE")
            g.merge(location_node, "NEW_DCYD", "LOCATION")
            g.merge(version_node, "NEW_DCYD", "VERSION")
            g.merge(attacker_relation, "NEW_DCYD", "ATTACKER")
            g.merge(consequence_node, "NEW_DCYD", "CONSEQUENCE")
            g.merge(operation_node, "NEW_DCYD", "OPERATION")

            g.merge(cwe_relation, "NEW_DCYD", "CVE_ID")
            g.merge(cause_relation, "NEW_DCYD", "CVE_ID")
            g.merge(location_relation, "NEW_DCYD", "CVE_ID")
            g.merge(version_relation, "NEW_DCYD", "CVE_ID")
            g.merge(attacker_relation, "NEW_DCYD", "CVE_ID")
            g.merge(consequence_relation, "NEW_DCYD", "CVE_ID")
            g.merge(operation_relation, "NEW_DCYD", "CVE_ID")

            # i += 1
            # if i == 10:
            #     break

    # 以下为neo4j代码，如需代码运行，请放入g.run(...)内运行，将...替换为下列代码
    # MATCH (p: Person {name:"贾宝玉"})-[k:丫鬟]-(r)
    # return p,k,r
    # MATCH (p1:Person {name:"贾宝玉"}),(p2:Person{name:"香菱"}),p=shortestpath((p1)-[*..10]-(p2))
    # RETURN p
