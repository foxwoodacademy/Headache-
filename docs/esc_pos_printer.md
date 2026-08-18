ESC/POS & Bluetooth printing notes

Target: inexpensive ESC/POS-compatible Bluetooth thermal printers ($30-$100).

Approach (Android)
- Use Android Bluetooth API to discover/pair and open RFCOMM socket to the printer.
- Send ESC/POS byte sequences for text, bold, alignment, and small logo bitmaps.
- Provide a small print helper that formats estimate data into receipt lines and sends bytes.

Testing
- If you don't have a printer, many printers support a paired debug via serial emulators or can be tested later. The print helper will include a simulation mode that logs output to the console.

Common libs and references
- ESC/POS command refs: https://reference.epson-biz.com/modules/ref_escpos/index.php
- Android BT examples: many public samples show connecting to devices via BluetoothSocket

