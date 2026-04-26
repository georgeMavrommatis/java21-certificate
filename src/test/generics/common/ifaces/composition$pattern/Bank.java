package test.generics.common.ifaces.composition$pattern;

/*Class represnt a composition of features implemented by other classes.*/
public class Bank  implements Depositing, Authenticate, Withdrawing{

    private Security security;
    private Account account;

    @Override
    public void authenticate() {
        security.authenticate();
    }

    @Override
    public void deposit() {
        account.deposit();
    }

    @Override
    public void withdraw() {

        account.withdraw();

    }
}
