class ShippingCostsService {
    public int calculate(String countryCode) {
        return countryCode.equals("NL") ? 5 : 15;
    }
}

class ShippingCostsStub extends ShippingCostsService {
    private int customCost;

    public ShippingCostsStub(int customCost) {
        this.customCost = customCost;
    }

    @Override
    public int calculate(String countryCode) {
        return customCost;
    }
}

class OrderService {
    private ShippingCostsService shippingService;

    public OrderService(ShippingCostsService shippingService) {
        this.shippingService = shippingService;
    }

    public void processOrder(String countryCode) {
        int shippingCosts = shippingService.calculate(countryCode);
        System.out.println("Shipping costs: €" + shippingCosts);
    }
}

class Main {
    public static void main(String[] args) {
        OrderService realOrder = new OrderService(new ShippingCostsService());
        realOrder.processOrder("BE");

        OrderService testOrder = new OrderService(new ShippingCostsStub(7));
        testOrder.processOrder("FR");
    }
}




