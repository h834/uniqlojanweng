package q5;

import android.util.Log;
import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponItem_;
import h2.j0;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28119b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f28118a = i10;
        this.f28119b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z10;
        boolean z11 = true;
        switch (this.f28118a) {
            case 0:
                i this$0 = (i) this.f28119b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return Integer.valueOf(j.a(this$0.f28123a, "next_alarm_manager_id"));
            case 1:
                z7.u this$02 = (z7.u) this.f28119b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                QueryBuilder<CouponItem> builder = this$02.f38134b.i();
                Intrinsics.checkNotNullExpressionValue(builder, "builder");
                builder.f(CouponItem_.isSynced, false);
                Query<CouponItem> a10 = builder.a();
                Intrinsics.checkNotNullExpressionValue(a10, "builder.build()");
                String[] strArr = (String[]) a10.a(new a8.g(new PropertyQuery(a10, CouponItem_.memberCouponId), 5));
                Intrinsics.checkNotNullExpressionValue(strArr, "findStrings(...)");
                return zr.m.m(strArr);
            case 2:
                a8.i this$03 = (a8.i) this.f28119b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                String e10 = this$03.e(null);
                if (e10.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 || Intrinsics.a(e10, this$03.f408c.b())) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 3:
                f8.e this$04 = (f8.e) this.f28119b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                return Integer.valueOf(this$04.f13617a.f8120a.getInt("type_iq_speech_bubble_close_counter", 0));
            case 4:
                j8.e this$05 = (j8.e) this.f28119b;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                String simpleName = j8.b.class.getSimpleName();
                j8.a b9 = this$05.f17850b.b();
                if (b9 != null) {
                    Log.d(simpleName, "Use remote cache mapping");
                } else {
                    b9 = this$05.f17850b.c();
                    Log.d(simpleName, "Use app local mapping");
                }
                return this$05.f17851c.c(b9);
            case 5:
                xe.q qVar = ((xe.w) this.f28119b).f35645g;
                qVar.getClass();
                ye.f.a();
                j0 j0Var = qVar.f35611c;
                df.d dVar = (df.d) j0Var.f15337c;
                String str = (String) j0Var.f15336b;
                dVar.getClass();
                if (!new File(dVar.f11951c, str).exists()) {
                    String e11 = qVar.e();
                    if (e11 == null || !qVar.f35617j.c(e11)) {
                        z11 = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    df.d dVar2 = (df.d) j0Var.f15337c;
                    String str2 = (String) j0Var.f15336b;
                    dVar2.getClass();
                    new File(dVar2.f11951c, str2).delete();
                }
                return Boolean.valueOf(z11);
            default:
                of.b bVar = (of.b) this.f28119b;
                synchronized (bVar) {
                    bVar.f25819a.get().h(System.currentTimeMillis(), bVar.f25821c.get().a());
                }
                return null;
        }
    }
}
