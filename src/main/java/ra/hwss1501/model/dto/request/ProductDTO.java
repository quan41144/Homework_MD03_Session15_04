package ra.hwss1501.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ProductDTO {
    @NotBlank(message = "Không được để trống tên sp!")
    private String name;
    private String description;
    @Min(value = 0, message = "Giá trị của sản phẩm luôn dương")
    private BigDecimal price;
    private String size;
    private String toppings;
}
