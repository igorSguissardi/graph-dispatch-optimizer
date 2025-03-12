from neo4j import GraphDatabase


uri = "bolt://localhost:7687"
username = "neo4j"
password = "semgas100"  


driver = GraphDatabase.driver(uri, auth=(username, password))

def test_connection():
    with driver.session() as session:
        
        result = session.run("RETURN 'Conectado com sucesso!' AS mensagem")
        for record in result:
            print(record["mensagem"])

if __name__ == "__main__":
    test_connection()
    driver.close()
