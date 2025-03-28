import pandas as pd
from neo4j import GraphDatabase

uri = "bolt://localhost:7687"
username = "neo4j"
password = "semgas100"

driver = GraphDatabase.driver(uri, auth=(username, password))

def create_homebase_nodes(file_path):
    df = pd.read_csv(file_path)
    print(f"HomeBases CSV: {len(df)} linhas")

    with driver.session() as session:
        for _, row in df.iterrows():
            # Normalização de nome para minúsculas e remoção de espaços extras
            nome_normalizado = str(row["Nome"]).strip().lower()

            query = (
                "CREATE (hb:HomeBase {"
                "nome: $nome, "
                "endereco: $endereco, "
                "horario: $horario, "
                "zona: $zona"
                "})"
            )
            params = {
                "nome": nome_normalizado,
                "endereco": str(row["HomeBase"]).strip(),
                "horario": str(row["Horriodetrabalho"]).strip(),
                "zona": str(row["ZonaHB"]).strip()
            }
            session.run(query, **params)
    print("HomeBase nodes criados com sucesso.")

def create_nota_nodes(file_path):
    df = pd.read_csv(file_path)
    print(f"Notas CSV: {len(df)} linhas")

    with driver.session() as session:
        for _, row in df.iterrows():
            # Normalização de gasista para minúsculas e remoção de espaços extras
            gasista_normalizado = str(row["Gasista"]).strip().lower()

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
                "categoria": str(row["Categoria"]).strip(),
                "nota": str(row["Nota"]).strip(),
                "data_criacao": str(row["Dtcriao"]).strip(),
                "zona_atendimento": str(row["ZonadeAtendimento"]).strip(),
                "gasista": gasista_normalizado,
                "endereco": str(row["Endereo"]).strip(),
                "procedencia": str(row["Procedncia"]).strip(),
                "txt_code": str(row["Txtcodecodif"]).strip()
            }
            session.run(query, **params)
    print("Nota nodes criados com sucesso.")

'''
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
                "LONGITUDE: $LONGITUDE"
                "})"
            )
            params = {
                "Gravidade": row["Gravidade"],
                "IDNota": row["IDNota"],
                "DatadaNota": row["DatadaNota"],
                "CD_ZONA_ATENDIMENTO": row["CD_ZONA_ATENDIMENTO"],
                "DS_RUA": row["DS_RUA"],
                "LATITUDE": row["LATITUDE"],
                "LONGITUDE": row["LONGITUDE"]
            }
            session.run(query, **params)
    print("NotaAno nodes criados com sucesso.")
'''

if __name__ == "__main__":
    create_homebase_nodes("t_home_bases.csv")
    create_nota_nodes("t_notas.csv")
    # create_notaAno_nodes("t_notas_ano.csv")
    driver.close()
