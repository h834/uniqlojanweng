package ml;

import com.fastretailing.data.login.entity.Login;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: NativeLoginMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<nl.a, Login> {
    @Override // w7.x
    public final nl.a a(Login login) {
        Login entity = login;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new nl.a(entity.getResult().getMemberId(), entity.getResult().getBasketId());
    }

    @Override // w7.x
    @NotNull
    public final List<nl.a> b(@NotNull List<? extends Login> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Login entity = (Login) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
