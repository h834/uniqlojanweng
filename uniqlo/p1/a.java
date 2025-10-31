package p1;

import android.widget.EditText;
import androidx.annotation.NonNull;

/* compiled from: EmojiEditTextHelper.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C0356a f26951a;

    /* compiled from: EmojiEditTextHelper.java */
    /* renamed from: p1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0356a extends b {

        /* renamed from: a, reason: collision with root package name */
        public final EditText f26952a;

        /* renamed from: b, reason: collision with root package name */
        public final g f26953b;

        public C0356a(@NonNull EditText editText) {
            this.f26952a = editText;
            g gVar = new g(editText);
            this.f26953b = gVar;
            editText.addTextChangedListener(gVar);
            if (p1.b.f26955b == null) {
                synchronized (p1.b.f26954a) {
                    if (p1.b.f26955b == null) {
                        p1.b.f26955b = new p1.b();
                    }
                }
            }
            editText.setEditableFactory(p1.b.f26955b);
        }
    }

    /* compiled from: EmojiEditTextHelper.java */
    /* loaded from: classes.dex */
    public static class b {
    }

    public a(@NonNull EditText editText) {
        if (editText != null) {
            this.f26951a = new C0356a(editText);
            return;
        }
        throw new NullPointerException("editText cannot be null");
    }
}
