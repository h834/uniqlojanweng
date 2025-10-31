package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;
import io.objectbox.flatbuffers.a;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class StringMapConverter implements PropertyConverter<Map<String, String>, byte[]> {
    private static final AtomicReference<a> cachedBuilder = new AtomicReference<>();

    @Override // io.objectbox.converter.PropertyConverter
    public byte[] convertToDatabaseValue(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        a andSet = cachedBuilder.getAndSet(null);
        if (andSet == null) {
            andSet = new a(new up.a(512), 3);
        }
        int size = andSet.f17393b.size();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                andSet.k(entry.getKey(), entry.getValue());
            } else {
                throw new IllegalArgumentException("Map keys or values must not be null");
            }
        }
        andSet.c(size, null);
        ByteBuffer d5 = andSet.d();
        byte[] bArr = new byte[d5.limit()];
        d5.get(bArr);
        if (d5.limit() <= 262144) {
            ((up.a) andSet.f17392a).f32769b = 0;
            andSet.f17393b.clear();
            andSet.f17394c.clear();
            andSet.f17395d.clear();
            cachedBuilder.getAndSet(andSet);
        }
        return bArr;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public Map<String, String> convertToEntityProperty(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        up.a aVar = new up.a(bArr, bArr.length);
        int i10 = aVar.f32769b - 1;
        byte[] bArr2 = aVar.f32768a;
        byte b9 = bArr2[i10];
        int i11 = i10 - 1;
        FlexBuffers.d f10 = new FlexBuffers.f(aVar, i11 - b9, b9, bArr2[i11] & 255).f();
        int i12 = f10.f17389d;
        FlexBuffers.c c10 = f10.c();
        FlexBuffers.i iVar = new FlexBuffers.i(f10.f17380a, f10.f17381b, f10.f17382c);
        HashMap hashMap = new HashMap((int) ((i12 / 0.75d) + 1.0d));
        for (int i13 = 0; i13 < i12; i13++) {
            hashMap.put(c10.a(i13).toString(), iVar.b(i13).g());
        }
        return hashMap;
    }
}
