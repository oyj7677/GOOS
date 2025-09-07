import org.junit.After;
import org.junit.Test;

public class AuctionSniperEndToEndTest {
    private final FakeAuctionServer auction = new FakeAuctionServer("item-54321");
    private final ApplicationRunner application = new ApplicationRunner();

    @Test public void sniperJoinsAuctionUntilAuctionClose() throws Exception {
        auction.startSellingItem(); // 1단계
        application.startBiddingIn(auction); // 2단계
        auction.hasReceivedJoinRequestFromSniper(); // 3단계
        auction.announceClosed(); // 4단계
        application.showsSniperHasLostAuction(); // 5단계
    }

    @After public void stopAuction() {
        auction.stop();
    }

    @After public void stopApplication() {
        application.stop();
    }
}
