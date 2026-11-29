package
giftshop.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="customer")
public class Customer{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Integer customerId;
    @Column(name="fist_name",nullable=false,length=50)
    private String fistName;
    @Column(name="last_name",nullable=false,length=50)
    private String lasttName;
    @Column(name="street",nullable=false,length=100)
    private String street;
    @Column(name="city",nullable=false,length=50)
    private String city;
    @Column(name="building_num",nullable=false,length=20)
    private String buildingNum;
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;
    @Column(name="registration_date")
    private LocalDate registrationDate;
    @OneToMany(mappedBy="customer")
    private List<CustomerPhone>phones=new ArrayList<>();
    public Customer(){}
    public Integer getCustomerId() {
    return customerId;
}

public void setCustomerId(Integer customerId) {
    this.customerId = customerId;
}

public String getFirstName() {
    return fistName;
}

public void setFirstName(String firstName) {
    this.fistName = firstName;
}

public String getLastName() {
    return lasttName;
}

public void setLastName(String lastName) {
    this.lasttName = lastName;
}

public String getStreet() {
    return street;
}

public void setStreet(String street) {
    this.street = street;
}

public String getCity() {
    return city;
}

public void setCity(String city) {
    this.city = city;
}

public String getBuildingNum() {
    return buildingNum;
}

public void setBuildingNum(String buildingNum) {
    this.buildingNum = buildingNum;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public LocalDate getRegistrationDate() {
    return registrationDate;
}

public void setRegistrationDate(LocalDate registrationDate) {
    this.registrationDate = registrationDate;
}

public List<CustomerPhone> getPhones() {
    return phones;
}

public void setPhones(List<CustomerPhone> phones) {
    this.phones = phones;
}
}
    
