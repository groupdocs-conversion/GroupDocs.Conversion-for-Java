package com.groupdocs.conversion.examples.basic_usage;

import com.groupdocs.conversion.Converter;
import com.groupdocs.conversion.contracts.PossibleConversions;
import com.groupdocs.conversion.contracts.TargetConversion;
import com.groupdocs.conversion.examples.Constants;

public class GetAllPossibleConversions {
    public static void run() {
        // In 26.11, supplying a source initializes the registry for the static query.
        try (Converter converter = new Converter(Constants.SAMPLE_DOCX)) {
            for (PossibleConversions conversions : Converter.getAllPossibleConversions()) {
                System.out.printf("Source format: %s%n", conversions.getSource().getDescription());
                for (TargetConversion conversion : conversions.getAll()) {
                    System.out.printf("\t...can be converted to %s format as %s conversion.%n",
                            conversion.getFormat().getExtension(),
                            conversion.isPrimary() ? "primary" : "secondary");
                }
            }
        }

        System.out.println("\nAll possible conversions retrieved successfully.");
    }
}
