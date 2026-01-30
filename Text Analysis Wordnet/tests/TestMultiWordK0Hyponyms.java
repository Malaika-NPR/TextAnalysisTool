import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import browser.NgordnetQueryType;
import edu.princeton.cs.algs4.StdRandom;
import main.AutograderBuddy;
import main.WordNet;
import org.junit.jupiter.api.Test;

import java.util.*;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** Tests the case where the list of words is length greater than 1, but k is still zero. */
public class TestMultiWordK0Hyponyms {
    // this case doesn't use the NGrams dataset at all, so the choice of files is irrelevant
    public static final String VERY_SHORT_WORDS_FILE = "data/ngrams/very_short.csv";
    public static final String TOTAL_COUNTS_FILE = "data/ngrams/total_counts.csv";
    public static final String SMALL_SYNSET_FILE = "data/wordnet/synsets16.txt";
    public static final String SMALL_HYPONYM_FILE = "data/wordnet/hyponyms16.txt";
    public static final String LARGE_SYNSET_FILE = "data/wordnet/synsets.txt";
    public static final String LARGE_HYPONYM_FILE = "data/wordnet/hyponyms.txt";

    private static final String SMALL_WORDS_FILE = "data/ngrams/top_14377_words.csv";
    private static final String WORDS_FILE = "data/ngrams/top_49887_words.csv";
    private static final String HYPONYMS_FILE_SUBSET = "data/wordnet/hyponyms1000-subgraph.txt";
    private static final String SYNSETS_FILE_SUBSET = "data/wordnet/synsets1000-subgraph.txt";


    /**
     * This is an example from the spec.
     */
    @Test
    public void testOccurrenceAndChangeK0() {
        NgordnetQueryHandler studentHandler = AutograderBuddy.getHyponymsHandler(
                VERY_SHORT_WORDS_FILE, TOTAL_COUNTS_FILE, SMALL_SYNSET_FILE, SMALL_HYPONYM_FILE);
        List<String> words = List.of("occurrence", "change");

        NgordnetQuery nq = new NgordnetQuery(words, 0, 0, 0, NgordnetQueryType.HYPONYMS);
        String actual = studentHandler.handle(nq);
        String expected = "[alteration, change, increase, jump, leap, modification, saltation, transition]";
        assertThat(actual).isEqualTo(expected);
    }
}

//    @Test
//    public void testSmallMultiWordQueryK0() {
//        // Initialize the handler with appropriate files (adjust paths as necessary)
//        NgordnetQueryHandler studentHandler = AutograderBuddy.getHyponymsHandler(
//                "data/ngrams/frequency-small.csv", TOTAL_COUNTS_FILE, "data/wordnet/synsets11.txt", "data/wordnet/hyponyms11.txt");
//        List<String> words = Arrays.asList("district", "AS");
//        String expected = "[AS, American_Samoa, Eastern_Samoa]";
//        NgordnetQuery nq = new NgordnetQuery(words, 0, 0, 0, NgordnetQueryType.HYPONYMS);
//        String actual = studentHandler.handle(nq);
//        assertThat(actual).isEqualTo(expected);
//    }
//}

        /**
         * This is an example from the spec.
         */
//    @Test
//    public void testMK0() {
//        NgordnetQueryHandler studentHandler = AutograderBuddy.getHyponymsHandler(
//                "data/ngrams/frequency-EECS.csv", TOTAL_COUNTS_FILE,"data/wordnet/synsets-EECS.txt", "data/wordnet/hyponyms-EECS.txt");
//        List<String> words = List.of("CS61B");
//
//        NgordnetQuery nq = new NgordnetQuery(words, 2000, 2020, 0, NgordnetQueryType.HYPONYMS);
//        String actual = studentHandler.handle(nq);
//        String expected = "[CS162, CS170, CS172, CS174, CS176, CS188, CS189, CS191, bean]";
//        assertThat(actual).isEqualTo(expected);
//    }
////    @Test
//    public void testwjump() {
//        NgordnetQueryHandler studentHandler = AutograderBuddy.getHyponymsHandler(
//                VERY_SHORT_WORDS_FILE, TOTAL_COUNTS_FILE, SMALL_SYNSET_FILE, SMALL_HYPONYM_FILE);
//        List<String> words = List.of("jump", "start");
//
//        NgordnetQuery nq = new NgordnetQuery(words, 0, 0, 0, NgordnetQueryType.HYPONYMS);
//        String actual = studentHandler.handle(nq);
//        String expected = "[Moro_reflex, bounce, bound, caper, capriole, flinch, header, hop, hurdle, jump, jumping, jumping_up_and_down, leap, leaping, parachuting, pounce, quantum_jump, quantum_leap, saltation, skydiving, spring, start, startle, startle_reaction, startle_reflex, startle_response, vault, wince]";
//        assertThat(actual).isEqualTo(expected);
//    }
//    @Test
//    public void testOccurrence() {
//        NgordnetQueryHandler studentHandler = AutograderBuddy.getHyponymsHandler(
//                VERY_SHORT_WORDS_FILE, TOTAL_COUNTS_FILE, LARGE_SYNSET_FILE, LARGE_HYPONYM_FILE);
//        List<String> words = List.of("bird", "indigo_bird");
//
//        NgordnetQuery nq = new NgordnetQuery(words, 0, 0, 0, NgordnetQueryType.HYPONYMS);
//        String actual = studentHandler.handle(nq);
//        String expected = "[Passerina_cyanea, indigo_bird, indigo_bunting, indigo_finch]";
//        String[] expectedArray = stringToArray(expected);
//        String[] actualArray = stringToArray(actual);
//        int count = 0;
//        for (String word : expectedArray) {
//            if (Arrays.asList(actualArray).contains(word)) {
//                count++;
//            }
//        }
//        System.out.println(count);
//        assertThat(actual).isEqualTo(expected);
//    }
//
//
//    public static String[] stringToArray(String words) {
//        // Remove the square brackets
//        String trimmedInput = words.substring(1, words.length() - 1);
//        // Split the string into an array
//        String[] items = trimmedInput.split(",");
//        return items;
//    }
//}
