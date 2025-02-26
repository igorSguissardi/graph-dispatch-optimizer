/**
 * Representa a base operacional de um trabalhador, contendo um identificador e um endereço.
 */
public class HomeBase {

    private Integer id;
    private Address address;

    /**
     * Constrói um objeto HomeBase com o identificador e endereço especificados.
     *
     * @param id      o identificador único da base operacional
     * @param address o endereço da base operacional
     */
    public HomeBase(Integer id, Address address) {
        this.id = setId(id);
        this.address = setAddress(address);
    }

    /**
     * Retorna o identificador da base operacional.
     *
     * @return o identificador da base
     */
    public Integer getId() {
        return id;
    }

    /**
     * Define o identificador da base operacional.
     *
     * @param id o novo identificador da base
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Retorna o endereço da base operacional.
     *
     * @return o endereço da base
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Define o endereço da base operacional.
     *
     * @param address o novo endereço da base
     */
    public void setAddress(Address address) {
        this.address = address;
    }
}
