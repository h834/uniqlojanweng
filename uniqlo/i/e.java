package i;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import i.f;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import w.g;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f16592b;

    public /* synthetic */ e(Context context, int i10) {
        this.f16591a = i10;
        this.f16592b = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r5 != null) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        r0.h hVar;
        Object obj;
        Context f10;
        int i10 = this.f16591a;
        Context context = this.f16592b;
        switch (i10) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (r0.a.a()) {
                            Iterator<WeakReference<f>> it = f.f16599i.iterator();
                            while (true) {
                                g.a aVar = (g.a) it;
                                if (aVar.hasNext()) {
                                    f fVar = (f) ((WeakReference) aVar.next()).get();
                                    if (fVar != null && (f10 = fVar.f()) != null) {
                                        obj = f10.getSystemService("locale");
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            if (obj != null) {
                                hVar = new r0.h(new r0.j(f.b.a(obj)));
                                if (hVar.f28962a.isEmpty()) {
                                    String b9 = r.b(context);
                                    Object systemService = context.getSystemService("locale");
                                    if (systemService != null) {
                                        f.b.b(systemService, f.a.a(b9));
                                    }
                                }
                                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                            hVar = r0.h.f28961b;
                            if (hVar.f28962a.isEmpty()) {
                            }
                            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        } else {
                            hVar = f.f16595c;
                            break;
                        }
                    }
                }
                f.f16598f = true;
                return;
            default:
                androidx.profileinstaller.c.b(context, new o.b(2), androidx.profileinstaller.c.f5427a, false);
                return;
        }
    }
}
