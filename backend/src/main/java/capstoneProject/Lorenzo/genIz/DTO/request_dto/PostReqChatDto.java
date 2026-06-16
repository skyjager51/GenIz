package capstoneProject.Lorenzo.genIz.DTO.request_dto;

public class PostReqChatDto {
    private String chatName;
    private Integer chat_id;

    public PostReqChatDto(){
    }

    public PostReqChatDto(String chatName) {
        this.chatName = chatName;
    }

    public String getChatName() {
        return chatName;
    }

    public void setChatName(String chatName) {
        this.chatName = chatName;
    }

    public Integer getChat_id() {
        return chat_id;
    }

    public void setChat_id(Integer chat_id) {
        this.chat_id = chat_id;
    }
    
}
