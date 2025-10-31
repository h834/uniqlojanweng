package m1;

import es.j;
import j1.h;
import j1.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.i;

/* compiled from: PreferenceDataStoreFactory.kt */
/* loaded from: classes.dex */
public final class b implements h<e> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h<e> f23037a;

    /* compiled from: PreferenceDataStoreFactory.kt */
    @es.e(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {85}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends j implements Function2<e, cs.a<? super e>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f23038a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f23039b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<e, cs.a<? super e>, Object> f23040c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super e, ? super cs.a<? super e>, ? extends Object> function2, cs.a<? super a> aVar) {
            super(2, aVar);
            this.f23040c = function2;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            a aVar2 = new a(this.f23040c, aVar);
            aVar2.f23039b = obj;
            return aVar2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(e eVar, cs.a<? super e> aVar) {
            return ((a) create(eVar, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f23038a;
            if (i10 != 0) {
                if (i10 == 1) {
                    i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                i.b(obj);
                e eVar = (e) this.f23039b;
                this.f23038a = 1;
                obj = this.f23040c.invoke(eVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            e eVar2 = (e) obj;
            ((m1.a) eVar2).f23035b.set(true);
            return eVar2;
        }
    }

    public b(@NotNull p delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f23037a = delegate;
    }

    @Override // j1.h
    @NotNull
    public final zs.e<e> a() {
        return this.f23037a.a();
    }

    @Override // j1.h
    public final Object b(@NotNull Function2<? super e, ? super cs.a<? super e>, ? extends Object> function2, @NotNull cs.a<? super e> aVar) {
        return this.f23037a.b(new a(function2, null), aVar);
    }
}
