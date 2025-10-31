package h5;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WorkManagerImplExt.kt */
/* loaded from: classes.dex */
public final /* synthetic */ class m0 extends ms.i implements ls.q<Context, androidx.work.a, s5.b, WorkDatabase, n5.l, r, List<? extends t>> {

    /* renamed from: q, reason: collision with root package name */
    public static final m0 f15502q = new m0();

    public m0() {
        super(6, n0.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    public final List e(Object obj, Object obj2, s5.b p22, WorkDatabase p32, n5.l p42, r p52) {
        Context p02 = (Context) obj;
        androidx.work.a p12 = (androidx.work.a) obj2;
        Intrinsics.checkNotNullParameter(p02, "p0");
        Intrinsics.checkNotNullParameter(p12, "p1");
        Intrinsics.checkNotNullParameter(p22, "p2");
        Intrinsics.checkNotNullParameter(p32, "p3");
        Intrinsics.checkNotNullParameter(p42, "p4");
        Intrinsics.checkNotNullParameter(p52, "p5");
        String str = v.f15557a;
        k5.b bVar = new k5.b(p02, p32, p12);
        q5.n.a(p02, SystemJobService.class, true);
        g5.l.d().a(v.f15557a, "Created SystemJobScheduler and enabled SystemJobService");
        Intrinsics.checkNotNullExpressionValue(bVar, "createBestAvailableBackg…kDatabase, configuration)");
        return zr.p.e(bVar, new i5.c(p02, p12, p42, p52, new k0(p52, p22), p22));
    }
}
