import pandas as pd
from neo4j import GraphDatabase

uri = "bolt://localhost:7687"
username = "neo4j"
password = "123teste@"  

driver = GraphDatabase.driver(uri, auth=(username, password))

def create_homebase_nodes(file_path):
    df = pd.read_csv(file_path)
    # Exibe quantas linhas foram lidas para debug 
    print(f"HomeBases CSV: {len(df)} linhas")
    
    with driver.session() as session:
        for _, row in df.iterrows():
            query = (
                "CREATE (hb:HomeBase {"
                "nome: $nome, "
                "endereco: $endereco, "
                "horario: $horario, "
                "zona: $zona"
                "})"
            )
            params = {
                "nome": row["Nome"],
                "endereco": row["HomeBase"],
                "horario": row["Horriodetrabalho"],
                "zona": row["ZonaHB"]
            }
            session.run(query, **params)
    print("HomeBase nodes criados com sucesso.")

def create_nota_nodes(file_path):
    # Lê todos os dados do CSV de Notas
    df = pd.read_csv(file_path)
    print(f"Notas CSV: {len(df)} linhas")
    
    with driver.session() as session:
        for _, row in df.iterrows():
            query = (
                "CREATE (n:Nota {"
                "categoria: $categoria, "
                "nota: $nota, "
                "data_criacao: $data_criacao, "
                "zona_atendimento: $zona_atendimento, "
                "gasista: $gasista, "
                "endereco: $endereco, "
                "procedencia: $procedencia, "
                "txt_code: $txt_code"
                "})"
            )
            params = {
                "categoria": row["Categoria"],
                "nota": row["Nota"],
                "data_criacao": row["Dtcriao"],
                "zona_atendimento": row["ZonadeAtendimento"],
                "gasista": row["Gasista"],
                "endereco": row["Endereo"],
                "procedencia": row["Procedncia"],
                "txt_code": row["Txtcodecodif"]
            }
            session.run(query, **params)
    print("Nota nodes criados com sucesso.")
    
def create_notaAno_nodes(file_path):
        df = pd.read_csv(file_path)
        print(f"NotasAno CSV: {len(df)} linhas")
        
        with driver.session() as session:
            for _, row in df.iterrows():
                query = (
                    "CREATE (na:NotaAno {"
                    "Gravidade: $Gravidade, "
                    "IDNota: $IDNota, "
                    "DatadaNota: $DatadaNota, "
                    "CD_ZONA_ATENDIMENTO: $CD_ZONA_ATENDIMENTO, "
                    "DS_RUA: $DS_RUA, "
                    "LATITUDE: $LATITUDE, "
                    "LONGITUDE: $LONGITUDE "
                    "})"
                )
                params = {
                    "Gravidade": row["Gravidade"],
                    "IDNota": row["IDNota"],
                    "DatadaNota": row["DatadaNota"],
                    "CD_ZONA_ATENDIMENTO": row["CD_ZONA_ATENDIMENTO"],
                    "DS_RUA": row["DS_RUA"],
                    "LATITUDE": row["LATITUDE"],
                    "LONGITUDE": row["LONGITUDE"],
                }
                session.run(query, **params)
        print("NotaAno nodes criados com sucesso.")

if __name__ == "__main__":
    
    create_homebase_nodes("apps/grafo_alg1/data/t_home_bases.csv")
    create_nota_nodes("apps/grafo_alg1/data/t_notas.csv")
    create_notaAno_nodes("apps/grafo_alg1/data/t_notas_um_ano.csv")
    driver.close()
