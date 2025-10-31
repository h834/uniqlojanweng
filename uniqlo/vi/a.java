package vi;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: AutoFocusManager.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayList f33441g;

    /* renamed from: a, reason: collision with root package name */
    public boolean f33442a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f33443b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f33444c;

    /* renamed from: d, reason: collision with root package name */
    public final Camera f33445d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f33446e;

    /* renamed from: f, reason: collision with root package name */
    public final b f33447f;

    /* compiled from: AutoFocusManager.java */
    /* renamed from: vi.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0481a implements Handler.Callback {
        public C0481a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            a aVar = a.this;
            aVar.getClass();
            if (i10 == 1) {
                aVar.b();
                return true;
            }
            return false;
        }
    }

    /* compiled from: AutoFocusManager.java */
    /* loaded from: classes2.dex */
    public class b implements Camera.AutoFocusCallback {
        public b() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public final void onAutoFocus(boolean z10, Camera camera) {
            a.this.f33446e.post(new androidx.activity.l(this, 21));
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        f33441g = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public a(Camera camera, e eVar) {
        C0481a c0481a = new C0481a();
        this.f33447f = new b();
        this.f33446e = new Handler(c0481a);
        this.f33445d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        eVar.getClass();
        boolean contains = f33441g.contains(focusMode);
        this.f33444c = contains;
        Log.i("a", "Current focus mode '" + focusMode + "'; use auto focus? " + contains);
        this.f33442a = false;
        b();
    }

    public final synchronized void a() {
        if (!this.f33442a && !this.f33446e.hasMessages(1)) {
            Handler handler = this.f33446e;
            handler.sendMessageDelayed(handler.obtainMessage(1), 2000L);
        }
    }

    public final void b() {
        if (this.f33444c && !this.f33442a && !this.f33443b) {
            try {
                this.f33445d.autoFocus(this.f33447f);
                this.f33443b = true;
            } catch (RuntimeException e10) {
                Log.w("a", "Unexpected exception while focusing", e10);
                a();
            }
        }
    }

    public final void c() {
        this.f33442a = true;
        this.f33443b = false;
        this.f33446e.removeMessages(1);
        if (this.f33444c) {
            try {
                this.f33445d.cancelAutoFocus();
            } catch (RuntimeException e10) {
                Log.w("a", "Unexpected exception while cancelling focusing", e10);
            }
        }
    }
}
