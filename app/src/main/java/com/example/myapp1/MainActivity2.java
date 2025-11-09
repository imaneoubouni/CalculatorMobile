package com.example.myapp1;



import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import android.view.Menu;
import android.view.MenuItem;



import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    TextView textView;
    TextView textView2;
    Button btn0,btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btnplus,btnmoins , btnfois,btnequal,btnsign,btndivise,btnroot,btnpower2,btninverse,btnMC,btnMR,btnMplus,btnMS,btnMmoins,btnC,btnCE,btnpourcentage,btndelete,btncomma;
    Boolean op, equalpressed=false;
    Toast toast;
    double result;
    double val1,val2;
    String operand = "";

    // Variable mémoire
    final double[] memory = {0};


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_standard) {
            Toast.makeText(this, "Standard", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_scientifique) {
            Toast.makeText(this, "Scientifique", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_convertisseur) {
            Toast.makeText(this, "Convertisseur", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_temperature) {
            Toast.makeText(this, "Température", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        //partie instantiation
        textView = findViewById(R.id.textView);
        textView2 = findViewById(R.id.textView2);
        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        btnplus = findViewById(R.id.btnplus);
        btnmoins = findViewById(R.id.btnmoins);
        btnfois = findViewById(R.id.btnfois);
        btndivise = findViewById(R.id.btndivise);
        btnequal = findViewById(R.id.btnequal);
        btnroot = findViewById(R.id.btnroot);
        btnpower2 = findViewById(R.id.btnpower2);
        btnsign = findViewById(R.id.btnsign);
        btninverse = findViewById(R.id.btninverse);
        btnC = findViewById(R.id.btnC);
        btnCE = findViewById(R.id.btnCE);
        btnMC = findViewById(R.id.btnMC);
        btnMR = findViewById(R.id.btnMR);
        btnMplus = findViewById(R.id.btnMplus);
        btnpourcentage = findViewById(R.id.btnpourcentage);
        btndelete = findViewById(R.id.btndelete);
        btncomma = findViewById(R.id.btncomma);
        op = false;


        //nombers:
        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("0");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "0");
                }
            }
        });
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("1");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "1");
                }
            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String tmp = textView2.getText().toString();
                if (tmp.equals("0") || op == true) {
                    textView2.setText("2");
                    op = false;
                } else {
                    textView2.setText(tmp + "2");
                }
            }
        });
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("3");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "3");
                }
            }
        });
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("4");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "4");
                }
            }
        });
        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("5");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "5");
                }
            }
        });
        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("6");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "6");
                }
            }
        });
        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("7");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "7");
                }
            }
        });
        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("8");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "8");
                }
            }
        });
        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textView2.getText().toString().equals("0") || op == true) {
                    textView2.setText("9");
                    op = false;
                } else {
                    textView2.setText(textView2.getText() + "9");
                }
            }
        });
        //operations:
        btnplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText(textView2.getText().toString() + "+");
                operand = "+";
                op = true;
                equalpressed = false;
                val1 = Double.parseDouble(textView2.getText().toString());
            }
        });
        btnmoins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText(textView2.getText().toString() + "-");
                operand = "-";
                op = true;
                equalpressed = false;
                val1 = Double.parseDouble(textView2.getText().toString());
            }
        });
        btndivise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText(textView2.getText().toString() + "/");
                operand = "/";
                op = true;
                equalpressed = false;
                val1 = Double.parseDouble(textView2.getText().toString());
            }
        });
        btnfois.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText(textView2.getText().toString() + "*");
                operand = "*";
                op = true;
                equalpressed = false;
                val1 = Double.parseDouble(textView2.getText().toString());
            }
        });
        btnequal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (equalpressed) {
                    return;
                }
                textView.setText(textView.getText().toString() + textView2.getText().toString() + "=");
                val2 = Double.parseDouble(textView2.getText().toString());
                switch (operand) {
                    case "+":
                        result = val1 + val2;
                        break;
                    case "-":
                        result = val1 - val2;
                        break;
                    case "/":
                        if (val2 == 0) {
                            textView2.setText("Erreur");
                            return;
                        } else {
                            result = val1 / val2;
                        }
                        break;
                    case "*":
                        result = val1 * val2;
                        break;
                }
                textView2.setText(String.valueOf(result));
                val1 = result;
                op = false;// on peut maintenant ajouter un autre operande
                equalpressed = true;
            }
        });
        // Effacer tout (C)
        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText("");
                textView2.setText("0");
                val1 = 0;
                val2 = 0;
                operand = "";
                equalpressed = false;
                op = false;
            }
        });

// Effacer la valeur actuelle (CE)
        btnCE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView2.setText("0");
            }
        });

// Supprimer le dernier chiffre
        btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = textView2.getText().toString();
                if (text.length() > 1) {
                    textView2.setText(text.substring(0, text.length() - 1));
                } else {
                    textView2.setText("0");
                }
            }
        });

// Changer le signe (+/-)
        btnsign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val = Double.parseDouble(textView2.getText().toString());
                val = val * -1;
                textView2.setText(String.valueOf(val));
            }
        });

// Racine carrée (√)
        btnroot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val = Double.parseDouble(textView2.getText().toString());
                if (val >= 0) {
                    textView2.setText(String.valueOf(Math.sqrt(val)));
                } else {
                    textView2.setText("Erreur");
                }
            }
        });

// Carré (x²)
        btnpower2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val = Double.parseDouble(textView2.getText().toString());
                textView2.setText(String.valueOf(val * val));
            }
        });

// Inverse (1/x)
        btninverse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val = Double.parseDouble(textView2.getText().toString());
                if (val != 0) {
                    textView2.setText(String.valueOf(1 / val));
                } else {
                    textView2.setText("Erreur");
                }
            }
        });

// Pourcentage (%)
        btnpourcentage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val = Double.parseDouble(textView2.getText().toString());
                textView2.setText(String.valueOf(val / 100));
            }
        });

// Virgule (.)
        btncomma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = textView2.getText().toString();
                if (!text.contains(".")) {
                    textView2.setText(text + ".");
                }
            }
        });


        if (btnMC != null) {
            btnMC.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    memory[0] = 0;
                    Toast.makeText(MainActivity2.this, "Mémoire effacée", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (btnMR != null) {
            btnMR.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView2.setText(String.valueOf(memory[0]));
                }
            });
        }

        if (btnMS != null) {
            btnMS.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    memory[0] = Double.parseDouble(textView2.getText().toString());
                    Toast.makeText(MainActivity2.this, "Mémoire enregistrée", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (btnMplus != null) {
            btnMplus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    memory[0] += Double.parseDouble(textView2.getText().toString());
                    Toast.makeText(MainActivity2.this, "Ajouté à la mémoire", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (btnMmoins != null) {
            btnMmoins.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    memory[0] -= Double.parseDouble(textView2.getText().toString());
                    Toast.makeText(MainActivity2.this, "Soustrait de la mémoire", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }}