package zm;

import android.app.Application;
import android.content.Intent;
import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;
import com.uniqlo.ja.catalogue.view.mobile.forceupdate.ForceUpdateActivity;
import com.uniqlo.ja.catalogue.view.mobile.maintenance.MaintenanceModeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zm.e;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function1<e.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39101a;

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39102a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.Withdrawn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.ForceUpdate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.MaintenanceMode.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.Green.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39102a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e eVar) {
        super(1);
        this.f39101a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(e.a aVar) {
        e.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = a.f39102a[it.ordinal()];
        e eVar = this.f39101a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    c cVar = eVar.h;
                    cVar.getClass();
                    Application application = cVar.f39074a;
                    Intent intent = new Intent(application, (Class<?>) MaintenanceModeActivity.class);
                    intent.setFlags(268468224);
                    application.startActivity(intent);
                }
            } else {
                c cVar2 = eVar.h;
                cVar2.getClass();
                Application application2 = cVar2.f39074a;
                Intent intent2 = new Intent(application2, (Class<?>) ForceUpdateActivity.class);
                intent2.setFlags(268468224);
                application2.startActivity(intent2);
            }
        } else {
            c cVar3 = eVar.h;
            cVar3.getClass();
            Application application3 = cVar3.f39074a;
            Intent intent3 = new Intent(application3, (Class<?>) WithdrawnActivity.class);
            intent3.setFlags(268468224);
            application3.startActivity(intent3);
        }
        return Unit.f21786a;
    }
}
