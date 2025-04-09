package inteli.DTO;

import inteli.Address;

/**
 * Representa a alocação de uma tarefa de nota para um trabalhador, contendo as informações
 * de identificação e localização de ambos, bem como o custo associado à alocação.
 * 
 * <p>
 * Essa classe é utilizada como um Data Transfer Object (DTO) para facilitar a transferência
 * de informações entre diferentes camadas da aplicação.
 * </p>
 */
public class Allocation {
    
    /**
     * Identificador da nota que será alocada.
     */
    public String noteId;
    
    /**
     * Identificador do trabalhador responsável pela alocação da nota.
     */
    public int workerId;
    
    /**
     * Endereço correspondente à localização da nota.
     */
    public Address noteLocation;
    
    /**
     * Endereço correspondente à localização do trabalhador.
     */
    public Address workerLocation;
    
    /**
     * Custo associado à alocação, representando o valor necessário para efetivar a operação.
     */
    public double cost;
}
