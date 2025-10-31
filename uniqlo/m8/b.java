package m8;

import dr.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;

/* compiled from: LocalizationDataManagerImplV1.kt */
/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f23130a;

    public b(@NotNull e remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        this.f23130a = remote;
    }

    @Override // m8.a
    @NotNull
    public final r a(boolean z10) {
        e eVar = this.f23130a;
        w7.b bVar = eVar.f23136b;
        return s.c(eVar.f23135a.a(bVar.a(), bVar.B0()), eVar.f23137c);
    }
}
