import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class CalculadoraApp extends JFrame {
    private JTextField campo1, campo2, resultado;
    private JTextArea historicoArea;
    private Calculadora calc = new Calculadora();
    private ArrayList<String> historico = new ArrayList<>();
    private char operacaoAtual = '+';

    public CalculadoraApp() {
        setTitle("Exercicio Calculadora");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(4, 2));
        campo1 = new JTextField();
        campo2 = new JTextField();
        resultado = new JTextField();
        resultado.setEditable(false);

        JButton somarBtn = new JButton("+");
        JButton subtrairBtn = new JButton("-");
        JButton multiplicarBtn = new JButton("*");
        JButton dividirBtn = new JButton("/");

        somarBtn.addActionListener(e -> setOperacao('+'));
        subtrairBtn.addActionListener(e -> setOperacao('-'));
        multiplicarBtn.addActionListener(e -> setOperacao('*'));
        dividirBtn.addActionListener(e -> setOperacao('/'));

        painelEntrada.add(new JLabel("Número 1:"));
        painelEntrada.add(campo1);
        painelEntrada.add(new JLabel("Número 2:"));
        painelEntrada.add(campo2);
        painelEntrada.add(somarBtn);
        painelEntrada.add(subtrairBtn);
        painelEntrada.add(multiplicarBtn);
        painelEntrada.add(dividirBtn);

        // Painel de resultado e histórico
        JPanel painelResultado = new JPanel(new BorderLayout());
        painelResultado.add(new JLabel("Resultado:"), BorderLayout.NORTH);
        painelResultado.add(resultado, BorderLayout.CENTER);

        historicoArea = new JTextArea();
        historicoArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(historicoArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Histórico"));

        add(painelEntrada, BorderLayout.NORTH);
        add(painelResultado, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        // Suporte ao teclado
        campo2.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyChar()) {
                    case '+', '-', '*', '/' -> setOperacao(e.getKeyChar());
                    case '\n' -> calcular(); // Enter
                }
            }
        });

        setVisible(true);
    }

    private void setOperacao(char op) {
        operacaoAtual = op;
        calcular();
    }

    private void calcular() {
        try {
            double a = Double.parseDouble(campo1.getText());
            double b = Double.parseDouble(campo2.getText());
            double res = switch (operacaoAtual) {
                case '+' -> calc.somar(a, b);
                case '-' -> calc.subtrair(a, b);
                case '*' -> calc.multiplicar(a, b);
                case '/' -> calc.dividir(a, b);
                default -> 0;
            };
            
            // 🔍 Verifica se deve mostrar como inteiro ou decimal
            boolean entradaInteira = isInteiro(a) && isInteiro(b);
            String resultadoFormatado;

            if (operacaoAtual == '/' || !entradaInteira) {
                resultadoFormatado = new DecimalFormat("#.##").format(res);
            } else {
                resultadoFormatado = String.valueOf((int) res);
            }

            resultado.setText(resultadoFormatado);

            String registro = a + " " + operacaoAtual + " " + b + " = " + resultadoFormatado;
            historico.add(registro);
            atualizarHistorico();
        } catch (NumberFormatException ex) {
            resultado.setText("Entrada inválida");
        } catch (ArithmeticException ex) {
            resultado.setText("Erro: " + ex.getMessage());
        }
    }

    // ✅ Método auxiliar para verificar se número é inteiro
    private boolean isInteiro(double num) {
        return num == Math.floor(num) && !Double.isInfinite(num);
    }

    private void atualizarHistorico() {
        historicoArea.setText("");
        for (String linha : historico) {
            historicoArea.append(linha + "\n");
        }
    }

    public static void main(String[] args) {
        new CalculadoraApp();
    }
}