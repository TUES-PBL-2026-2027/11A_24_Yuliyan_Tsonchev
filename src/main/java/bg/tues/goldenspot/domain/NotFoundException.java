package bg.tues.goldenspot.domain;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String what, Long id) {
        super(what + " with id " + id + " was not found");
    }
}
