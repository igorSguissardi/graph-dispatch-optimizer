from neo4j import GraphDatabase

# Configure a URI, usuário e senha da sua instância Neo4j
uri = "bolt://localhost:7687"
username = "neo4j"
password = "semgas100"  # Substitua pela sua senha

# Cria o driver de conexão
driver = GraphDatabase.driver(uri, auth=(username, password))

def test_connection():
    with driver.session() as session:
        # Executa uma query simples que retorna uma mensagem
        result = session.run("RETURN 'Conectado com sucesso!' AS mensagem")
        for record in result:
            print(record["mensagem"])

if __name__ == "__main__":
    test_connection()
    driver.close()
