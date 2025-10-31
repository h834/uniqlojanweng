package n1;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* compiled from: EmojiMetadata.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<o1.a> f23824d = new ThreadLocal<>();

    /* renamed from: a, reason: collision with root package name */
    public final int f23825a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final androidx.emoji2.text.h f23826b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f23827c = 0;

    public e(@NonNull androidx.emoji2.text.h hVar, int i10) {
        this.f23826b = hVar;
        this.f23825a = i10;
    }

    public final int a(int i10) {
        o1.a c10 = c();
        int a10 = c10.a(16);
        if (a10 != 0) {
            ByteBuffer byteBuffer = c10.f25536b;
            int i11 = a10 + c10.f25535a;
            return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
        }
        return 0;
    }

    public final int b() {
        o1.a c10 = c();
        int a10 = c10.a(16);
        if (a10 != 0) {
            int i10 = a10 + c10.f25535a;
            return c10.f25536b.getInt(c10.f25536b.getInt(i10) + i10);
        }
        return 0;
    }

    public final o1.a c() {
        ThreadLocal<o1.a> threadLocal = f23824d;
        o1.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new o1.a();
            threadLocal.set(aVar);
        }
        o1.b bVar = this.f23826b.f3286a;
        int a10 = bVar.a(6);
        if (a10 != 0) {
            int i10 = a10 + bVar.f25535a;
            int i11 = (this.f23825a * 4) + bVar.f25536b.getInt(i10) + i10 + 4;
            aVar.b(bVar.f25536b.getInt(i11) + i11, bVar.f25536b);
        }
        return aVar;
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        o1.a c10 = c();
        int a10 = c10.a(4);
        if (a10 != 0) {
            i10 = c10.f25536b.getInt(a10 + c10.f25535a);
        } else {
            i10 = 0;
        }
        sb2.append(Integer.toHexString(i10));
        sb2.append(", codepoints:");
        int b9 = b();
        for (int i11 = 0; i11 < b9; i11++) {
            sb2.append(Integer.toHexString(a(i11)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
