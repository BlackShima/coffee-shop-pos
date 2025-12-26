# ☕ Coffee Shop POS System

A simple yet powerful Point of Sale system for small coffee shops built with Java.

![Java](https://img.shields.io/badge/Java-17-orange)
![License](https://img.shields.io/badge/License-MIT-blue)
![Version](https://img.shields.io/badge/Version-1.0-green)

## ✨ Features

- 🛒 **Sales Management** - Easy-to-use interface for processing orders
- 💰 **Automatic VAT** - Calculates 7% VAT automatically
- 🎁 **Member Discount** - 10% discount for members
- 📊 **Daily Reports** - Generate daily sales summaries
- 📈 **Tax Reports** - Export monthly tax reports for government filing
- 💾 **Auto-save** - Automatically saves all transactions to CSV

## 🖥️ Screenshots
```
╔════════════════════════════════════════╗
║   ☕ COFFEE SHOP POS SYSTEM ☕         ║
╠════════════════════════════════════════╣
║  1. เปิดบิลขายสินค้า                  ║
║  2. ดูรายงานสรุปรายวัน                ║
║  3. สร้างรายงานสรุปรายวัน             ║
║  4. ส่งออกรายงานภาษีรายเดือน          ║
║  0. ออกจากโปรแกรม                     ║
╚════════════════════════════════════════╝
```

## 🚀 Quick Start

### Prerequisites

- Java JDK 17 or higher
- Linux/Mac/Windows OS

### Installation

1. Clone the repository
```bash
git clone https://github.com/yourusername/coffee-shop-pos.git
cd coffee-shop-pos
```

2. Compile the project
```bash
javac src/*.java
```

3. Run the program
```bash
# Linux/Mac
./run.sh

# Windows
run.bat
```

## 📦 Building JAR
```bash
# In IntelliJ IDEA
File → Project Structure → Artifacts → + → JAR → From modules with dependencies

# Or use command line
jar cfe CoffeeShopPOS.jar CoffeeShop -C src .
```

## 📂 Project Structure
```
CoffeeShop/
├── src/
│   ├── CoffeeShop.java      # Main program
│   ├── MenuItem.java        # Menu item class
│   ├── Receipt.java         # Receipt class
│   └── SalesLogger.java     # Data logging class
├── .gitignore
├── README.md
└── run.sh                   # Launch script
```

## 🛠️ Technologies

- **Language:** Java 17
- **Data Storage:** CSV files
- **Architecture:** Object-Oriented Programming (OOP)

## 📊 Data Files

The program automatically creates these files:

- `sales_records.csv` - All transaction records
- `daily_summary.txt` - Daily sales summary
- `tax_report_MM_YYYY.txt` - Monthly tax reports

⚠️ **Important:** These files are excluded from Git for privacy. Back them up regularly!

## 🔐 Data Privacy

Customer data is stored locally and never uploaded to GitHub. Always backup your `sales_records.csv` file.

## 🚧 Roadmap

- [ ] Add inventory management
- [ ] Implement SQLite database
- [ ] Create GUI with JavaFX
- [ ] Add user authentication
- [ ] Multi-store support
- [ ] Web-based version

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com

## 🙏 Acknowledgments

- Inspired by real coffee shop needs
- Built as a learning project for Java programming
- Special thanks to the open-source community

---

Made with ☕ and ❤️
