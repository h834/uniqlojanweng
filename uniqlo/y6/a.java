package y6;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import h7.k;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n6.v;
import y6.c;

/* compiled from: ByteBufferGifDecoder.java */
/* loaded from: classes.dex */
public final class a implements k6.i<ByteBuffer, c> {

    /* renamed from: f, reason: collision with root package name */
    public static final C0530a f36662f = new C0530a();

    /* renamed from: g, reason: collision with root package name */
    public static final b f36663g = new b();

    /* renamed from: a, reason: collision with root package name */
    public final Context f36664a;

    /* renamed from: b, reason: collision with root package name */
    public final List<ImageHeaderParser> f36665b;

    /* renamed from: c, reason: collision with root package name */
    public final b f36666c;

    /* renamed from: d, reason: collision with root package name */
    public final C0530a f36667d;

    /* renamed from: e, reason: collision with root package name */
    public final y6.b f36668e;

    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: y6.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0530a {
    }

    /* compiled from: ByteBufferGifDecoder.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayDeque f36669a;

        public b() {
            char[] cArr = k.f15616a;
            this.f36669a = new ArrayDeque(0);
        }
    }

    public a(Context context, ArrayList arrayList, o6.d dVar, o6.b bVar) {
        C0530a c0530a = f36662f;
        this.f36664a = context.getApplicationContext();
        this.f36665b = arrayList;
        this.f36667d = c0530a;
        this.f36668e = new y6.b(dVar, bVar);
        this.f36666c = f36663g;
    }

    public static int d(j6.c cVar, int i10, int i11) {
        int highestOneBit;
        int min = Math.min(cVar.f17810g / i11, cVar.f17809f / i10);
        if (min == 0) {
            highestOneBit = 0;
        } else {
            highestOneBit = Integer.highestOneBit(min);
        }
        int max = Math.max(1, highestOneBit);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            StringBuilder j10 = androidx.activity.b.j("Downsampling GIF, sampleSize: ", max, ", target dimens: [", i10, "x");
            j10.append(i11);
            j10.append("], actual dimens: [");
            j10.append(cVar.f17809f);
            j10.append("x");
            j10.append(cVar.f17810g);
            j10.append("]");
            Log.v("BufferGifDecoder", j10.toString());
        }
        return max;
    }

    @Override // k6.i
    public final boolean a(@NonNull ByteBuffer byteBuffer, @NonNull k6.g gVar) {
        ImageHeaderParser.ImageType imageType;
        ByteBuffer byteBuffer2 = byteBuffer;
        if (((Boolean) gVar.c(i.f36707b)).booleanValue()) {
            return false;
        }
        if (byteBuffer2 == null) {
            imageType = ImageHeaderParser.ImageType.UNKNOWN;
        } else {
            List<ImageHeaderParser> list = this.f36665b;
            int size = list.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    ImageHeaderParser.ImageType a10 = list.get(i10).a(byteBuffer2);
                    if (a10 != ImageHeaderParser.ImageType.UNKNOWN) {
                        imageType = a10;
                        break;
                    }
                    i10++;
                } else {
                    imageType = ImageHeaderParser.ImageType.UNKNOWN;
                    break;
                }
            }
        }
        if (imageType != ImageHeaderParser.ImageType.GIF) {
            return false;
        }
        return true;
    }

    @Override // k6.i
    public final v<c> b(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull k6.g gVar) {
        j6.d dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.f36666c;
        synchronized (bVar) {
            j6.d dVar2 = (j6.d) bVar.f36669a.poll();
            if (dVar2 == null) {
                dVar2 = new j6.d();
            }
            dVar = dVar2;
            dVar.f17815b = null;
            Arrays.fill(dVar.f17814a, (byte) 0);
            dVar.f17816c = new j6.c();
            dVar.f17817d = 0;
            ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            dVar.f17815b = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            dVar.f17815b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            e c10 = c(byteBuffer2, i10, i11, dVar, gVar);
            b bVar2 = this.f36666c;
            synchronized (bVar2) {
                dVar.f17815b = null;
                dVar.f17816c = null;
                bVar2.f36669a.offer(dVar);
            }
            return c10;
        } catch (Throwable th2) {
            b bVar3 = this.f36666c;
            synchronized (bVar3) {
                dVar.f17815b = null;
                dVar.f17816c = null;
                bVar3.f36669a.offer(dVar);
                throw th2;
            }
        }
    }

    public final e c(ByteBuffer byteBuffer, int i10, int i11, j6.d dVar, k6.g gVar) {
        Bitmap.Config config;
        int i12 = h7.f.f15608b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            j6.c b9 = dVar.b();
            if (b9.f17806c > 0 && b9.f17805b == 0) {
                if (gVar.c(i.f36706a) == k6.b.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                int d5 = d(b9, i10, i11);
                C0530a c0530a = this.f36667d;
                y6.b bVar = this.f36668e;
                c0530a.getClass();
                j6.e eVar = new j6.e(bVar, b9, byteBuffer, d5);
                eVar.i(config);
                eVar.c();
                Bitmap b10 = eVar.b();
                if (b10 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + h7.f.a(elapsedRealtimeNanos));
                    }
                    return null;
                }
                return new e(new c(new c.a(new g(com.bumptech.glide.c.b(this.f36664a), eVar, i10, i11, t6.a.f31535b, b10))));
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + h7.f.a(elapsedRealtimeNanos));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + h7.f.a(elapsedRealtimeNanos));
            }
        }
    }
}
