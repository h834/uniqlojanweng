package l1;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ts.h;
import ws.g0;

/* compiled from: PreferenceDataStoreDelegate.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f22040a;

    /* renamed from: b, reason: collision with root package name */
    public final k1.b<m1.e> f22041b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function1<Context, List<j1.c<m1.e>>> f22042c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final g0 f22043d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f22044e;

    /* renamed from: f, reason: collision with root package name */
    public volatile m1.b f22045f;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull String name, k1.b<m1.e> bVar, @NotNull Function1<? super Context, ? extends List<? extends j1.c<m1.e>>> produceMigrations, @NotNull g0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f22040a = name;
        this.f22041b = bVar;
        this.f22042c = produceMigrations;
        this.f22043d = scope;
        this.f22044e = new Object();
    }

    public final Object a(Object obj, h property) {
        m1.b bVar;
        Context thisRef = (Context) obj;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        m1.b bVar2 = this.f22045f;
        if (bVar2 == null) {
            synchronized (this.f22044e) {
                if (this.f22045f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    k1.b<m1.e> bVar3 = this.f22041b;
                    Function1<Context, List<j1.c<m1.e>>> function1 = this.f22042c;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.f22045f = m1.d.a(bVar3, function1.invoke(applicationContext), this.f22043d, new b(applicationContext, this));
                }
                bVar = this.f22045f;
                Intrinsics.c(bVar);
            }
            return bVar;
        }
        return bVar2;
    }
}
