package Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Order {
    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "delivery_boy_id")
    private Deliverboy deliveryBoy;

    private int quantity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Deliverboy getDeliveryBoy() {
		return deliveryBoy;
	}

	public void setDeliveryBoy(Deliverboy deliveryBoy) {
		this.deliveryBoy = deliveryBoy;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Order(Product product, Deliverboy deliveryBoy, int quantity) {
		super();
		this.product = product;
		this.deliveryBoy = deliveryBoy;
		this.quantity = quantity;
	}

	public Order(int id, Product product, Deliverboy deliveryBoy, int quantity) {
		super();
		this.id = id;
		this.product = product;
		this.deliveryBoy = deliveryBoy;
		this.quantity = quantity;
	}

	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", product=" + product + ", deliveryBoy=" + deliveryBoy + ", quantity=" + quantity
				+ "]";
	}

   
}
