'use strict';

const { exec } = require('child_process');
const fs = require('fs');
const path = require('path');
const util = require('util');
const express = require('express');
const mysql = require('mysql');

const INVOICE_DIRECTORY = '/srv/invoices';

const app = express();
app.use(express.json());

const connection = mysql.createConnection({ host: 'localhost', user: 'shop', database: 'shop' });

app.get('/orders', (req, res) => {
  const customer = req.query.customer;
  connection.query("SELECT id FROM orders WHERE customer = '" + customer + "'", (error, rows) => {
    if (error) {
      res.status(500).send(error.stack);
      return;
    }
    res.send('<h1>Orders of ' + customer + '</h1><p>' + rows.length + ' orders</p>');
  });
});

app.get('/invoice', (req, res) => {
  fs.readFile(path.join(INVOICE_DIRECTORY, req.query.file), (error, content) => {
    if (error) {
      res.sendStatus(404);
      return;
    }
    res.send(content);
  });
});

app.get('/ping', (req, res) => {
  exec('ping -c 1 ' + req.query.host, (error, stdout) => res.send(stdout));
});

app.post('/calculate', (req, res) => {
  res.json({ result: eval(req.body.expression) });
});

app.get('/validate', (req, res) => {
  const isValid = /^(\w+\s?)*$/.test(req.query.text);
  res.json({ isValid });
});

app.post('/password-reset', (req, res) => {
  const password = Math.random().toString(36).substring(2);
  connection.query('UPDATE users SET password = ? WHERE email = ?', [password, req.body.email], () => {
    res.sendStatus(204);
  });
});

app.listen(3000);
