package y0;

import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;

/* compiled from: InputContentInfoCompat.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final b f36450a;

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class a implements b {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final InputContentInfo f36451a;

        public a(@NonNull Object obj) {
            this.f36451a = (InputContentInfo) obj;
        }

        @NonNull
        public final Object a() {
            return this.f36451a;
        }

        public final void b() {
            this.f36451a.requestPermission();
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    public d(@NonNull a aVar) {
        this.f36450a = aVar;
    }
}
