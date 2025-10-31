package s8;

import com.fastretailing.data.remoteconfig.entity.RemoteConfigEntity;
import hr.a0;
import ir.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: RemoteConfigDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c<T> implements a<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f30570a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<T, RemoteConfigEntity> f30571b;

    public c(@NotNull e remote, @NotNull x<T, RemoteConfigEntity> mapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f30570a = remote;
        this.f30571b = mapper;
    }

    @Override // s8.a
    @NotNull
    public final a0 a() {
        tr.b<Exception> bVar = this.f30570a.f30576c;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // s8.a
    @NotNull
    public final n x() {
        e eVar = this.f30570a;
        eVar.getClass();
        ir.a aVar = new ir.a(new a1.d(eVar, 6));
        Intrinsics.checkNotNullExpressionValue(aVar, "create(...)");
        n nVar = new n(aVar, new b(this));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }
}
