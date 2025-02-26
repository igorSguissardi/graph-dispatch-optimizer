/**
 * Representa um trabalhador com nome, região, horários de início e término e sua base de atuação.
 */
public class Worker {

    private String name;
    private String region;
    private int initHour;
    private int endHour;
    private HomeBase homeBase;

    /**
     * Constrói um objeto Worker com o nome, região, horário de início, horário de término e a base de atuação especificados.
     *
     * @param name     o nome do trabalhador
     * @param region   a região do trabalhador
     * @param initHour o horário de início do trabalho
     * @param endHour  o horário de término do trabalho
     * @param homeBase a base de atuação do trabalhador
     */
    public Worker(String name, String region, int initHour, int endHour, HomeBase homeBase) {
        this.name = setName(name);
        this.region = setRegion(region);
        this.initHour = setInitHour(initHour);
        this.endHour = setEndHour(endHour);
        this.homeBase = setHomeBase(homeBase);
        }

    /**
     * Retorna o nome do trabalhador.
     *
     * @return o nome do trabalhador
     */
    public String getName() {
        return name;
    }

    /**
     * Define o nome do trabalhador.
     *
     * @param name o novo nome do trabalhador
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retorna a região do trabalhador.
     *
     * @return a região do trabalhador
     */
    public String getRegion() {
        return region;
    }

    /**
     * Define a região do trabalhador.
     *
     * @param region a nova região do trabalhador
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Retorna o horário de início do trabalhador.
     *
     * @return o horário de início
     */
    public int getInitHour() {
        return initHour;
    }

    /**
     * Define o horário de início do trabalhador.
     *
     * @param initHour o novo horário de início
     */
    public void setInitHour(int initHour) {
        this.initHour = initHour;
    }

    /**
     * Retorna o horário de término do trabalhador.
     *
     * @return o horário de término
     */
    public int getEndHour() {
        return endHour;
    }

    /**
     * Define o horário de término do trabalhador.
     *
     * @param endHour o novo horário de término
     */
    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }

    /**
     * Retorna a base de atuação do trabalhador.
     *
     * @return a base de atuação
     */
    public HomeBase getHomeBase() {
        return homeBase;
    }

    /**
     * Define a base de atuação do trabalhador.
     *
     * @param homeBase a nova base de atuação
     */
    public void setHomeBase(HomeBase homeBase) {
        this.homeBase = homeBase;
    }
}
