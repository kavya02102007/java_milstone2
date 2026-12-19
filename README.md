# Milestone 4: Safe File Parsing with Exceptions

Java program that reads a fictional deliveries file line by line (format: `item,quantity,supplier`), skips blank and `#` comment lines, catches bad numbers and lines without exactly three fields, throws a custom `InvalidQuantityException` for zero or negative quantities, and prints a summary of accepted and rejected lines. A missing file gives a friendly message instead of a stack trace.

## Files
- `InvalidQuantityException.java` - custom checked exception (carries the file line number)
- `DeliveryParser.java` - main program
- `deliveries.txt` - sample input file
- `output_deliveries.txt` - output for deliveries.txt
- `output_missing_file.txt` - output for a missing file

## Commands I ran
```
javac InvalidQuantityException.java DeliveryParser.java
java DeliveryParser deliveries.txt
java DeliveryParser missing.txt
```

## Output for deliveries.txt
```
Reading file: deliveries.txt
-----------------------------------
Line 2 accepted: Rice Bags,50,Sharma Traders
Line 3 accepted: Notebooks,120,Paper Hub
Line 10 accepted: Phone Chargers,25,Gadget World
Line 12 accepted: Soap,15,Care Supplies

========== SUMMARY ==========
Accepted lines : 4
Total quantity : 210
Rejected lines : 5
  - Line 5: quantity is not a valid number -> "Pencils,abc,Paper Hub"
  - Line 6: expected exactly 3 fields but found 2 -> "USB Cables,30"
  - Line 7: Invalid quantity -5 (must be greater than 0) -> "Earphones,-5,Gadget World"
  - Line 9: Invalid quantity 0 (must be greater than 0) -> "Sugar,0,Sharma Traders"
  - Line 11: expected exactly 3 fields but found 4 -> "Shampoo,40,Care Supplies,Extra"
```

## Output for a missing file
```
Reading file: missing.txt
-----------------------------------
Sorry, the file 'missing.txt' could not be found. Please check the file name and location, then try again.
```
