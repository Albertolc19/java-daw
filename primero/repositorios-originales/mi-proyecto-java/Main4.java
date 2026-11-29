import Banco.cuentaBancaria;

                    "2. Realizar transferencia.\n" +
                    "3. Reintegrar o retirar dinero.\n" +
                    "4. Cambiar clave.\n" +
                    "5. Conocer saldo.\n" +
                    "6. Salir.  ");
            e=sc.nextInt();
            switch (e){
                case 1:
                    System.out.println("Intrduce el dinero que quieres ingrear");
                    ingresarDinero=sc.nextInt();

                    break;
                case 2:
                    System.out.println("Intrduce el dinero que queiras tranferir y a quien");
                    realizarTranserencia=sc.nextInt();

                    break;
                case 3:
                    retirarDinero=sc.nextInt();
                    break;
                case 4:
                    camiarClave=sc.nextInt();
                    break;
                case 5:
                    conocerSaldo=sc.nextInt();
                    break;
            }
        }while (e==6);

    }
}