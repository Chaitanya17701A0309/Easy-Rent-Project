@Controller
@RequestMapping("/test")
public class TestController {

    @ResponseBody
    @RequestMapping
    public String test() {
        return "APP IS RUNNING";
    }
}
