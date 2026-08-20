package br.com.fipetable.UserInteraction;

import br.com.fipetable.Model.BrandData;
import br.com.fipetable.Model.ModelData;
import br.com.fipetable.Model.VehicleData;
import br.com.fipetable.Service.ApiConsumption;
import br.com.fipetable.Service.DataConvert;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Menu {
    private Scanner scan = new Scanner(System.in);
    private ApiConsumption apiConsumption  = new ApiConsumption();
    private DataConvert convert = new DataConvert();

    private final String ADRESS = "https://parallelum.com.br/fipe/api/v1/";

    public void showMenu() {

        System.out.println("**** OPÇÕES ****");
        System.out.println("Carro \nMoto \nCaminhão");
        var type = scan.nextLine().toLowerCase();

        type = switch (type){
            case "carro" -> "carros";
            case "moto" -> "motos";
            case "caminhão", "caminhao" -> "caminhoes";
            default -> {
                System.out.println("Digite um veículo válido.");
                yield type;
            }
        };

        var json = apiConsumption.obtainData(ADRESS + type + "/marcas");
        List<BrandData> brands = convert.obtainList(json, BrandData.class);

        brands.stream()
                .forEach(m -> System.out.println
                        ("Cód: " + m.code() + "       Marca: " + m.branding()));

        System.out.println("Informe o Código da marca para a consulta: ");
        var brandCode = scan.nextInt();
        scan.nextLine();

        json = apiConsumption.obtainData(ADRESS + type + "/marcas/" + brandCode + "/modelos");
        ModelData response = convert.obtainData(json, ModelData.class);

        response.models().stream()
                .forEach(v -> System.out.println
                        ("Cód: " + v.code() + "       Descrição: " + v.description()));

        System.out.println("Digite o nome do veículo que deseja buscar: ");
        var vehicleName = scan.nextLine();

        List <VehicleData> vehicles = response.models().stream()
                .filter(v -> v.description().toLowerCase()
                        .contains(vehicleName.toLowerCase()))
                .collect(Collectors.toList());

        vehicles.stream()
                        .forEach(v -> System.out.println(
                                "Cód: " + v.code() + "       Descrição: " + v.description()));

        System.out.println("Digite o código do modelo para consultar valores: ");
        var modelCode = scan.nextLine();

        json = apiConsumption.obtainData(ADRESS + type + "/marcas/" + brandCode + "/modelos/" + modelCode + "/anos");
        List<VehicleData> years = convert.obtainList(json, VehicleData.class);
        List<VehicleData> vehicleYear = new ArrayList<>();

        for (int i = 0; i < years.size(); i++) {
            json = apiConsumption.obtainData(ADRESS + type + "/marcas/" +
                    brandCode + "/modelos/" + modelCode + "/anos/" + years.get(i).code());
            VehicleData dataByYear = convert.obtainData(json, VehicleData.class);
            vehicleYear.add(dataByYear);
        }

        vehicleYear.stream()
                .forEach(v -> System.out.println("\nModelo: " + v.model() + "\nMarca: " + v.brand() +
                        "\nAno do modelo: " + v.year() + "\nPreço: " + v.price()));
    }
}
