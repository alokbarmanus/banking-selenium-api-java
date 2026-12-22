const API_BASE_URL = "http://localhost:8089";

// PAGE 1: LOGIN
function doLogin() {
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    fetch(API_BASE_URL + "/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username: username, password: password })
    })
    .then(response => response.json())
    .then(data => {
        if (data.status === "success") {
            document.getElementById("welcomeMessage").innerText = "Welcome, " + data.username + "!";
            showPage("accountSummaryPage");
            loadAccountSummary();
        } else {
            document.getElementById("errorMessage").classList.remove("hidden");
        }
    })
    .catch(error => {
        document.getElementById("errorMessage").classList.remove("hidden");
        console.error("Error:", error);
    });
}

// PAGE 2: ACCOUNT SUMMARY
function loadAccountSummary() {
    fetch(API_BASE_URL + "/api/accounts/summary", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById("accountNumber").innerText = data.accountNumber;
        document.getElementById("accountBalance").innerText = "$" + data.balance;
    })
    .catch(error => {
        console.error("Error loading account summary:", error);
    });
}

function showTransferPage() {
    document.getElementById("transferSuccess").classList.add("hidden");
    document.getElementById("transferError").classList.add("hidden");
    document.getElementById("toAccount").value = "";
    document.getElementById("transferAmount").value = "";
    showPage("transferPage");
}

function showAccountSummary() {
    showPage("accountSummaryPage");
}

// PAGE 3: TRANSFER MONEY
function doTransfer() {
    const toAccount = document.getElementById("toAccount").value;
    const amount = document.getElementById("transferAmount").value;

    fetch(API_BASE_URL + "/api/transfer", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ toAccount: toAccount, amount: amount })
    })
    .then(response => response.json())
    .then(data => {
        if (data.status === "success") {
            document.getElementById("transferSuccess").classList.remove("hidden");
            document.getElementById("transferError").classList.add("hidden");
        } else {
            document.getElementById("transferError").classList.remove("hidden");
            document.getElementById("transferSuccess").classList.add("hidden");
        }
    })
    .catch(error => {
        document.getElementById("transferError").classList.remove("hidden");
        console.error("Error:", error);
    });
}

// PAGE 4: TRANSACTIONS
function showTransactionsPage() {
    showPage("transactionsPage");
    loadTransactions();
}

function loadTransactions() {
    document.getElementById("transactionList").innerHTML = "<p>Loading...</p>";

    fetch(API_BASE_URL + "/api/transactions", {
        method: "GET",
        headers: { "Content-Type": "application/json" }
    })
    .then(response => response.json())
    .then(data => {
        let html = "<table class='txn-table'>";
        html += "<tr><th>ID</th><th>Type</th><th>Amount</th><th>Date</th></tr>";
        data.transactions.forEach(txn => {
            html += "<tr>";
            html += "<td>" + txn.id + "</td>";
            html += "<td>" + txn.type + "</td>";
            html += "<td>$" + txn.amount + "</td>";
            html += "<td>" + txn.date + "</td>";
            html += "</tr>";
        });
        html += "</table>";
        document.getElementById("transactionList").innerHTML = html;
    })
    .catch(error => {
        document.getElementById("transactionList").innerHTML = "<p class='error'>Failed to load transactions.</p>";
        console.error("Error:", error);
    });
}

// LOGOUT
function doLogout() {
    document.getElementById("username").value = "";
    document.getElementById("password").value = "";
    document.getElementById("errorMessage").classList.add("hidden");
    showPage("loginPage");
}

// HELPER — show one page, hide others
function showPage(pageId) {
    const pages = ["loginPage", "accountSummaryPage", "transferPage", "transactionsPage"];
    pages.forEach(id => {
        document.getElementById(id).classList.add("hidden");
    });
    document.getElementById(pageId).classList.remove("hidden");
}
