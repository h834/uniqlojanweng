package m1;

import es.j;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import m1.e;
import org.jetbrains.annotations.NotNull;
import yr.i;
import zr.l0;

/* compiled from: Preferences.kt */
@es.e(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {329}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class f extends j implements Function2<e, cs.a<? super e>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f23043a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23044b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2<a, cs.a<? super Unit>, Object> f23045c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(Function2<? super a, ? super cs.a<? super Unit>, ? extends Object> function2, cs.a<? super f> aVar) {
        super(2, aVar);
        this.f23045c = function2;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        f fVar = new f(this.f23045c, aVar);
        fVar.f23044b = obj;
        return fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(e eVar, cs.a<? super e> aVar) {
        return ((f) create(eVar, aVar)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f23043a;
        if (i10 != 0) {
            if (i10 == 1) {
                a aVar2 = (a) this.f23044b;
                i.b(obj);
                return aVar2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i.b(obj);
        a aVar3 = new a((Map<e.a<?>, Object>) l0.l(((e) this.f23044b).a()), false);
        this.f23044b = aVar3;
        this.f23043a = 1;
        if (this.f23045c.invoke(aVar3, this) == aVar) {
            return aVar;
        }
        return aVar3;
    }
}
