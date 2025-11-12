package com.warehouse.warehouse_management.config;

import com.warehouse.warehouse_management.model.*;
import com.warehouse.warehouse_management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final ItemRepository itemRepository;
    private final VariantRepository variantRepository;

    @Override
    public void run(String... args) {
        Item tshirt = new Item();
        tshirt.setName("T-Shirt");
        tshirt.setDescription("Cotton T-Shirt");
        tshirt = itemRepository.save(tshirt);

        Variant v1 = new Variant();
        v1.setItem(tshirt);
        v1.setName("T-Shirt - Size M - Red");
        v1.setSku("TSH-M-RED");
        v1.setPrice(new BigDecimal("150000"));
        v1.setStockQuantity(100);
        variantRepository.save(v1);

        Variant v2 = new Variant();
        v2.setItem(tshirt);
        v2.setName("T-Shirt - Size L - Blue");
        v2.setSku("TSH-L-BLU");
        v2.setPrice(new BigDecimal("175000"));
        v2.setStockQuantity(50);
        variantRepository.save(v2);

        Item jeans = new Item();
        jeans.setName("Jeans");
        jeans.setDescription("Denim Jeans");
        jeans = itemRepository.save(jeans);

        Variant v3 = new Variant();
        v3.setItem(jeans);
        v3.setName("Jeans - Size 30");
        v3.setSku("JNS-30");
        v3.setPrice(new BigDecimal("300000"));
        v3.setStockQuantity(75);
        variantRepository.save(v3);

        Variant v4 = new Variant();
        v4.setItem(jeans);
        v4.setName("Jeans - Size 32");
        v4.setSku("JNS-32");
        v4.setPrice(new BigDecimal("325000"));
        v4.setStockQuantity(60);
        variantRepository.save(v4);

        System.out.println("✅ Sample data initialized!");
    }


}
