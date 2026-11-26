package net.rrworld.henrikval.client;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 
 */
public class ClientMain {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(HenrikApiClient.class);

	public static void main(String[] args) {
		
		HenrikApiClient client = new HenrikApiClient(args[0]);
		
		assertMethod(client.getAccountV1ById("2781553e-4c66-5aa5-97d2-c77ca69f5a64"), Optional<T>.class);
		assertMethod(client.getAccountV1ByTag("reuhreuh", "clown"));
		assertMethod(client.getAccountV2ByTag("reuhreuh", "clown"));
		assertMethod(client.getAccountV2ById("2781553e-4c66-5aa5-97d2-c77ca69f5a64"));
		
		assertMethod(client.getMMRV1ByTag("eu","reuhreuh", "clown"));
		assertMethod(client.getMMRV1ById("eu","2781553e-4c66-5aa5-97d2-c77ca69f5a64"));
		assertMethod(client.getMMRV2ByTag("eu","reuhreuh", "clown"));
		assertMethod(client.getMMRV2ById("eu","2781553e-4c66-5aa5-97d2-c77ca69f5a64"));
		assertMethod(client.getMMRV3ByTag("eu","pc" ,"reuhreuh", "clown"));
		assertMethod(client.getMMRV3ById("eu","pc","2781553e-4c66-5aa5-97d2-c77ca69f5a64"));
		
		assertMethod(client.getPlayerMMRHistoryV1("eu","2781553e-4c66-5aa5-97d2-c77ca69f5a64"));
		assertMethod(client.getPlayerMMRHistoryV1ByTag("eu","reuhreuh", "clown"));
		assertMethod(client.getPlayerMMRHistoryV2("eu","pc","2781553e-4c66-5aa5-97d2-c77ca69f5a64"));
		assertMethod(client.getPlayerMMRHistoryV2ByTag("eu","pc","reuhreuh", "clown"));
		/*
		assertMethod(client.getMatchesListV3ByTag);
		assertMethod(client.getMatchesListV3ById);
		assertMethod(client.getMatchesListV4ByTag);
		assertMethod(client.getMatchesListV4ById);
		assertMethod(client.getMatchV2);
		assertMethod(client.getMatchV4);
		
		assertMethod(client.getLeaderboardV1);
		assertMethod(client.getLeaderboardV2);
		assertMethod(client.getLeaderboardV3);
		
		assertMethod(client.searchPremierTeamV1);
		
		assertMethod(client.getPremierLeaderboardV1);
		assertMethod(client.getPremierTeamV1);
		assertMethod(client.getPremierTeamV1ById);
		assertMethod(client.getPremierTeamHistoryV1ByTag);
		assertMethod(client.getPremierTeamHistoryV1ById);
		
		assertMethod(client.getEsportScheduleV1);
		assertMethod(client.getEsportVlrEventsV2);
		assertMethod(client.getEsportVlrEventMatchesV2);
		assertMethod(client.getEsportVlrMatchV2);
		assertMethod(client.getEsportVlrTeamV2);
		assertMethod(client.getEsportVlrTeamMatchesV2);
		assertMethod(client.getEsportVlrTeamTransactionsV2);
		
		assertMethod(client.getEsportVlrPlayerV2);
		assertMethod(client.getEsportVlrPlayerMatchesV2);
		assertMethod(client.getStoredMatchesV1ByTag);
		assertMethod(client.getStoredMatchesV1ById);
		
		assertMethod(client.getStoredMMRHistoryV1ByTag);
		assertMethod(client.getStoredMMRHistoryV1ById);
		assertMethod(client.getStoredMMRHistoryV2ByTag);
		assertMethod(client.getStoredMMRHistoryV2ById);
		*/
	}

	private static <T> void assertMethod(Optional<T> response, Class<T> responseClass) {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		if (response.isEmpty()) {
			LOGGER.error("No response");
		} else {
			LOGGER.info(response.get().toString());
		}
	}
}
