package br.com.fiapbank.model;

public class ContaAcesso {
    private static final String REGEX_SENHA_FORTE = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";
    
    private final String senha;
    private final Integer tentativasRestantes;
    private final Boolean bloqueada;

    public ContaAcesso(String senha) {
        this(senha, 3, false);
    }

    private ContaAcesso(String senha, Integer tentativas, Boolean bloqueada) {
        if (senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
        }
        if (!senha.matches(REGEX_SENHA_FORTE)) {
            throw new IllegalArgumentException(
                "Senha fraca! Deve ter: mín. 8 caracteres, 1 número, 1 maiúscula e 1 caractere especial (!@#$%^&*()-_+=?><)"
            );
        }
        if (tentativas == null || tentativas < 0) {
            throw new IllegalArgumentException("Tentativas não pode ser nula ou negativa");
        }
        if (bloqueada == null) {
            throw new IllegalArgumentException("Status bloqueada não pode ser nulo");
        }
        
        this.senha = senha;
        this.tentativasRestantes = tentativas;
        this.bloqueada = bloqueada;
    }

    public Boolean autenticar(String senhaDigitada) {
        if (bloqueada) {
            throw new IllegalStateException("Conta bloqueada por excesso de tentativas");
        }
        if (senhaDigitada == null) {
            throw new IllegalArgumentException("Senha não pode ser nula");
        }
        return senha.equals(senhaDigitada);
    }

    public ContaAcesso decrementarTentativas() {
        if (bloqueada) {
            throw new IllegalStateException("Conta já está bloqueada");
        }
        Integer novasTentativas = tentativasRestantes - 1;
        Boolean novoBloqueio = novasTentativas <= 0;
        return new ContaAcesso(this.senha, novasTentativas, novoBloqueio);
    }

    public Integer getTentativasRestantes() {
        return tentativasRestantes;
    }

    public Boolean isBloqueada() {
        return bloqueada;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContaAcesso that = (ContaAcesso) obj;
        return senha.equals(that.senha) && 
               tentativasRestantes.equals(that.tentativasRestantes) && 
               bloqueada.equals(that.bloqueada);
    }

    @Override
    public int hashCode() {
        return senha.hashCode() ^ tentativasRestantes.hashCode() ^ bloqueada.hashCode();
    }
}
