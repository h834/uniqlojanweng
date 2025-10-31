package p1;

import android.text.Editable;
import androidx.annotation.NonNull;
import n1.i;

/* compiled from: EmojiEditableFactory.java */
/* loaded from: classes.dex */
public final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f26954a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile b f26955b;

    /* renamed from: c, reason: collision with root package name */
    public static Class<?> f26956c;

    public b() {
        try {
            f26956c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f26956c;
        if (cls != null) {
            return new i(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
