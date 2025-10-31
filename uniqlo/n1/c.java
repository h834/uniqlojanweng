package n1;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.r;

/* compiled from: EmojiCompatInitializer.java */
/* loaded from: classes.dex */
public final class c implements androidx.lifecycle.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.k f23818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f23819b;

    public c(EmojiCompatInitializer emojiCompatInitializer, androidx.lifecycle.k kVar) {
        this.f23819b = emojiCompatInitializer;
        this.f23818a = kVar;
    }

    @Override // androidx.lifecycle.d
    public final void b(@NonNull r rVar) {
        this.f23819b.getClass();
        b.a(Looper.getMainLooper()).postDelayed(new EmojiCompatInitializer.c(), 500L);
        this.f23818a.c(this);
    }
}
