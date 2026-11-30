class Cashier {
    int n, d, cnt;
    int[] p;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;
        this.cnt = 0;
        p = new int[201];

        for (int i = 0; i < products.length; i++) {
            p[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += p[product[i]] * amount[i];
        }

        if (cnt % n == 0) {
            bill *= (100 - d) / 100.0;
        }

        return bill;
    }
}
