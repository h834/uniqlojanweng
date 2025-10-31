package w7;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: Mapper.kt */
/* loaded from: classes.dex */
public interface x<To, From> {
    To a(From from);

    @NotNull
    List<To> b(@NotNull List<? extends From> list);

    @NotNull
    List c(j8.a aVar);
}
