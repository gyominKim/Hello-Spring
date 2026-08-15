package hello.hello_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
    @GetMapping("hello")
    public String hello(Model model){
        model.addAttribute("data", "hello!!");
        return "hello";
    }

    @GetMapping("hello-mvc")
    public String helloMvc(@RequestParam("name") String name, Model model){
        model.addAttribute("name" , name);
        return "hello-template";
    }

    @GetMapping("hello-string")
    @ResponseBody //http 통신 프로토콜 body부에 내가 데이터를 직접 넣어주겠다
    public String helloString(@RequestParam("name") String name){
        return "hello" + name; //"hello spring"

    }

    @GetMapping("hello-api")
    @ResponseBody //json으로 빈환하는게 기본적
    public Hello helloApi(@RequestParam("name") String name){
        Hello hello = new Hello(); //commend + shift + enter
        hello.setName(name);
        return hello;

    }
        // alt + insert
        static class Hello{
            private String name;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }
        }
}
