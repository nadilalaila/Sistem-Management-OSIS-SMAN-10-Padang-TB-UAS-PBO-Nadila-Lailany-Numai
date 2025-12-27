import java.util.Date;

public abstract class BaseEntity {
    protected int id;
    protected Date createdAt;

    public BaseEntity() {
        this.createdAt = new Date();
    }
}