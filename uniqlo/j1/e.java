package j1;

import j1.g;
import java.io.Serializable;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataMigrationInitializer.kt */
@es.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", l = {42, 57}, m = "runMigrations")
/* loaded from: classes.dex */
public final class e<T> extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public Serializable f17553a;

    /* renamed from: b, reason: collision with root package name */
    public Iterator f17554b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f17555c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g.a f17556d;

    /* renamed from: e, reason: collision with root package name */
    public int f17557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g.a aVar, cs.a<? super e> aVar2) {
        super(aVar2);
        this.f17556d = aVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f17555c = obj;
        this.f17557e |= Integer.MIN_VALUE;
        return g.a.a(this.f17556d, null, null, this);
    }
}
