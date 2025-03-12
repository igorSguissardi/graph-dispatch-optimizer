import streamlit as st
import streamlit.components.v1 as components

# 1) Configura a página para "wide" e define título
st.set_page_config(page_title="Gasista", layout="wide")

# 2) Injeta CSS para:
#    - Tornar todo o fundo azul (#004b87)
#    - Tornar a barra lateral também azul
#    - Remover padding padrão
st.markdown(
    """
    <style>
    /* Fundo principal do app */
    [data-testid="stAppViewContainer"] {
        background-color: #004b87 !important;
        background-image: none !important;
    }
    /* Remove background do cabeçalho do Streamlit */
    [data-testid="stHeader"] {
        background: none !important;
    }
    /* Deixa a barra lateral azul também */
    [data-testid="stSidebar"] {
        background-color: #004b87 !important;
    }
    /* Remove espaçamentos padrão do Streamlit */
    .block-container {
        padding: 0rem !important;
    }
    </style>
    """,
    unsafe_allow_html=True
)

# 3) HTML sem body { background: ... } 
#    para não conflitar com o fundo do Streamlit
#    Também ajustamos .content-container { margin: 0 auto; } para centralizar
html_code = """
<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <title>Página Gasista</title>
  <!-- Carrega a fonte Roboto Mono -->
  <link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300;400;700&display=swap"
        rel="stylesheet">
  <style>
    /* Reset básico */
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
    }
    /* Removemos o background do body
       para não competir com o fundo do Streamlit */
    body {
      font-family: 'Roboto Mono', monospace;
      color: #0D0A0B;
    }

    /* Barra de navegação superior */
    .top-nav {
      display: flex;
      align-items: center;
      background-color: #007cb6;
      padding: 10px 20px;
    }
    .nav-item {
      color: white;
      margin-right: 30px;
      font-size: 18px;
      cursor: pointer;
      text-transform: uppercase;
    }
    .nav-item.active {
      font-weight: 700;
      border-bottom: 2px solid white;
      padding-bottom: 4px;
    }

    /* Container principal - centraliza horizontalmente */
    .content-container {
      position: relative;
      width: 100%;
      max-width: 1200px;
      margin: 30px auto;  /* CENTRALIZA */
      padding: 0 20px;
    }

    /* Título e botão Gerar Alocação */
    .header-section {
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-bottom: 20px;
    }
    .header-section h2 {
      font-size: 24px;
      font-weight: 700;
      color: white;
      text-transform: uppercase;
    }
    .btn-gerar-alocacao {
      background-color: #a7cecb;
      color: #0D0A0B;
      border: none;
      padding: 10px 16px;
      border-radius: 4px;
      cursor: pointer;
      font-weight: 700;
      text-transform: uppercase;
    }
    .btn-gerar-alocacao:hover {
      background-color: #95bebe;
    }

    /* Retângulo translúcido */
    .table-section {
      position: relative;
      background-color: rgba(134,142,150, 0.4); /* cinza translúcido */
      border-radius: 6px;
      padding: 20px;
      min-height: 300px;
      z-index: 1;
    }

    /* Logo da Comgás atrás da tabela */
    .table-section::before {
      content: "";
      position: absolute;
      top: 50px;
      right: 50px;
      width: 150px;
      height: 150px;
      background-image: url("images-removebg-preview.png");
      background-repeat: no-repeat;
      background-size: contain;
      opacity: 0.9;
      filter: brightness(1.2) saturate(1.2);
      pointer-events: none;
      z-index: 0;
    }

    /* Tabela */
    .gasista-table {
      position: relative;
      z-index: 1; /* acima do logo */
      width: 100%;
      border-collapse: collapse;
    }
    .gasista-table thead tr {
      background-color: transparent;
    }
    .gasista-table th {
      font-weight: 700;
      font-size: 16px;
      text-transform: uppercase;
      color: #0D0A0B;
      padding: 10px 8px;
      border-bottom: 2px solid #0D0A0B;
    }
    .gasista-table td {
      padding: 10px 8px;
      font-size: 16px;
      color: #0D0A0B;
      border-bottom: 1px solid #0D0A0B;
      background-color: transparent;
    }

    /* Status: ocupado (vermelho), livre (verde) */
    .status-ocupado {
      background-color: #DB504A; 
      color: white;
      padding: 4px 8px;
      border-radius: 4px;
      font-weight: 700;
      text-transform: uppercase;
    }
    .status-livre {
      background-color: #69B44A; 
      color: white;
      padding: 4px 8px;
      border-radius: 4px;
      font-weight: 700;
      text-transform: uppercase;
    }

    /* Botão Exportar Alocação */
    .footer-section {
      margin-top: 20px;
      display: flex;
      justify-content: flex-end;
    }
    .btn-exportar {
      background-color: #f4ebbe;
      color: #0D0A0B;
      border: none;
      padding: 10px 16px;
      border-radius: 4px;
      cursor: pointer;
      font-weight: 700;
      text-transform: uppercase;
    }
    .btn-exportar:hover {
      background-color: #e5daa5;
    }
  </style>
</head>
<body>
  <!-- Barra de navegação -->
  <div class="top-nav">
    <div class="nav-item active">Gasista</div>
    <div class="nav-item">Home Base</div>
    <div class="nav-item">Infos</div>
  </div>

  <!-- Conteúdo principal -->
  <div class="content-container">
    <div class="header-section">
      <h2>Gasista</h2>
      <button class="btn-gerar-alocacao">Gerar Alocação</button>
    </div>

    <div class="table-section">
      <table class="gasista-table">
        <thead>
          <tr>
            <th>GASISTA</th>
            <th>ZONA</th>
            <th>HOME BASE</th>
            <th>STATUS</th>
            <th>CHAMADO</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>Cleiton</td>
            <td>023</td>
            <td>Rua M.M.D.C</td>
            <td><span class="status-ocupado">ocupado</span></td>
            <td>0987653</td>
          </tr>
          <tr>
            <td>Cleiton</td>
            <td>023</td>
            <td>Rua M.M.D.C</td>
            <td><span class="status-livre">livre</span></td>
            <td>---</td>
          </tr>
          <tr>
            <td>Cleiton</td>
            <td>023</td>
            <td>Rua M.M.D.C</td>
            <td><span class="status-ocupado">ocupado</span></td>
            <td>0988888</td>
          </tr>
          <tr>
            <td>Cleiton</td>
            <td>023</td>
            <td>Rua M.M.D.C</td>
            <td><span class="status-livre">livre</span></td>
            <td>---</td>
          </tr>
        </tbody>
      </table>

      <div class="footer-section">
        <button class="btn-exportar">Exportar Alocação</button>
      </div>
    </div>
  </div>
</body>
</html>
"""

# 4) Renderiza o HTML via components.html
components.html(html_code, height=1000, scrolling=True)
