package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;
import io.objectbox.flatbuffers.a;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class FlexObjectConverter implements PropertyConverter<Object, byte[]> {
    private static final AtomicReference<a> cachedBuilder = new AtomicReference<>();

    private void addMap(a aVar, String str, Map<Object, Object> map) {
        int size = aVar.f17393b.size();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                checkMapKeyType(key);
                String obj = key.toString();
                if (value instanceof Map) {
                    addMap(aVar, obj, (Map) value);
                } else if (value instanceof List) {
                    addVector(aVar, obj, (List) value);
                } else if (value instanceof String) {
                    aVar.k(obj, (String) value);
                } else if (value instanceof Boolean) {
                    aVar.e(obj, ((Boolean) value).booleanValue());
                } else if (value instanceof Byte) {
                    aVar.i(((Byte) value).intValue(), obj);
                } else if (value instanceof Short) {
                    aVar.i(((Short) value).intValue(), obj);
                } else if (value instanceof Integer) {
                    aVar.i(((Integer) value).intValue(), obj);
                } else if (value instanceof Long) {
                    aVar.i(((Long) value).longValue(), obj);
                } else if (value instanceof Float) {
                    aVar.g(obj, ((Float) value).floatValue());
                } else if (value instanceof Double) {
                    aVar.f(obj, ((Double) value).doubleValue());
                } else if (value instanceof byte[]) {
                    aVar.f17393b.add(aVar.n((byte[]) value, aVar.j(obj), 25, false));
                } else {
                    throw new IllegalArgumentException("Map values of this type are not supported: ".concat(value.getClass().getSimpleName()));
                }
            } else {
                throw new IllegalArgumentException("Map keys or values must not be null");
            }
        }
        aVar.c(size, str);
    }

    private void addValue(a aVar, Object obj) {
        if (obj instanceof Map) {
            addMap(aVar, null, (Map) obj);
            return;
        }
        if (obj instanceof List) {
            addVector(aVar, null, (List) obj);
            return;
        }
        if (obj instanceof String) {
            aVar.k(null, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            aVar.e(null, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Byte) {
            aVar.h(((Byte) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            aVar.h(((Short) obj).intValue());
            return;
        }
        if (obj instanceof Integer) {
            aVar.h(((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            aVar.i(((Long) obj).longValue(), null);
            return;
        }
        if (obj instanceof Float) {
            aVar.g(null, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            aVar.f(null, ((Double) obj).doubleValue());
        } else {
            if (obj instanceof byte[]) {
                aVar.f17393b.add(aVar.n((byte[]) obj, aVar.j(null), 25, false));
                return;
            }
            throw new IllegalArgumentException("Values of this type are not supported: ".concat(obj.getClass().getSimpleName()));
        }
    }

    private void addVector(a aVar, String str, List<Object> list) {
        int size = aVar.f17393b.size();
        Iterator<Object> it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ArrayList<a.b> arrayList = aVar.f17393b;
            if (hasNext) {
                Object next = it.next();
                if (next != null) {
                    if (next instanceof Map) {
                        addMap(aVar, null, (Map) next);
                    } else if (next instanceof List) {
                        addVector(aVar, null, (List) next);
                    } else if (next instanceof String) {
                        aVar.k(null, (String) next);
                    } else if (next instanceof Boolean) {
                        aVar.e(null, ((Boolean) next).booleanValue());
                    } else if (next instanceof Byte) {
                        aVar.h(((Byte) next).intValue());
                    } else if (next instanceof Short) {
                        aVar.h(((Short) next).intValue());
                    } else if (next instanceof Integer) {
                        aVar.h(((Integer) next).intValue());
                    } else if (next instanceof Long) {
                        aVar.i(((Long) next).longValue(), null);
                    } else if (next instanceof Float) {
                        aVar.g(null, ((Float) next).floatValue());
                    } else if (next instanceof Double) {
                        aVar.f(null, ((Double) next).doubleValue());
                    } else if (next instanceof byte[]) {
                        arrayList.add(aVar.n((byte[]) next, aVar.j(null), 25, false));
                    } else {
                        throw new IllegalArgumentException("List values of this type are not supported: ".concat(next.getClass().getSimpleName()));
                    }
                } else {
                    throw new IllegalArgumentException("List elements must not be null");
                }
            } else {
                a.b b9 = aVar.b(aVar.j(str), size, arrayList.size() - size, null);
                while (arrayList.size() > size) {
                    arrayList.remove(arrayList.size() - 1);
                }
                arrayList.add(b9);
                return;
            }
        }
    }

    private List<Object> buildList(FlexBuffers.i iVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i10 = iVar.f17389d;
        ArrayList arrayList = new ArrayList(i10);
        Boolean bool = null;
        for (int i11 = 0; i11 < i10; i11++) {
            FlexBuffers.f b9 = iVar.b(i11);
            boolean z15 = true;
            if (b9.f17388e == 9) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(buildMap(b9.f()));
            } else if (b9.j()) {
                arrayList.add(buildList(b9.i()));
            } else {
                int i12 = b9.f17388e;
                if (i12 == 5) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    arrayList.add(b9.g());
                } else {
                    if (i12 == 26) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        arrayList.add(Boolean.valueOf(b9.b()));
                    } else {
                        if (i12 != 1 && i12 != 6) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            if (bool == null) {
                                bool = Boolean.valueOf(shouldRestoreAsLong(b9));
                            }
                            if (bool.booleanValue()) {
                                arrayList.add(Long.valueOf(b9.e()));
                            } else {
                                arrayList.add(Integer.valueOf(b9.d()));
                            }
                        } else {
                            if (i12 != 3 && i12 != 8) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (z14) {
                                arrayList.add(Double.valueOf(b9.c()));
                            } else {
                                if (i12 != 25) {
                                    z15 = false;
                                }
                                if (z15) {
                                    arrayList.add(b9.a().b());
                                } else {
                                    throw new IllegalArgumentException("List values of this type are not supported: ".concat(FlexBuffers.f.class.getSimpleName()));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private Map<Object, Object> buildMap(FlexBuffers.d dVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i10 = dVar.f17389d;
        FlexBuffers.c c10 = dVar.c();
        FlexBuffers.i iVar = new FlexBuffers.i(dVar.f17380a, dVar.f17381b, dVar.f17382c);
        HashMap hashMap = new HashMap((int) ((i10 / 0.75d) + 1.0d));
        for (int i11 = 0; i11 < i10; i11++) {
            Object convertToKey = convertToKey(c10.a(i11).toString());
            FlexBuffers.f b9 = iVar.b(i11);
            boolean z15 = true;
            if (b9.f17388e == 9) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                hashMap.put(convertToKey, buildMap(b9.f()));
            } else if (b9.j()) {
                hashMap.put(convertToKey, buildList(b9.i()));
            } else {
                int i12 = b9.f17388e;
                if (i12 == 5) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    hashMap.put(convertToKey, b9.g());
                } else {
                    if (i12 == 26) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        hashMap.put(convertToKey, Boolean.valueOf(b9.b()));
                    } else {
                        if (i12 != 1 && i12 != 6) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            if (shouldRestoreAsLong(b9)) {
                                hashMap.put(convertToKey, Long.valueOf(b9.e()));
                            } else {
                                hashMap.put(convertToKey, Integer.valueOf(b9.d()));
                            }
                        } else {
                            if (i12 != 3 && i12 != 8) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (z14) {
                                hashMap.put(convertToKey, Double.valueOf(b9.c()));
                            } else {
                                if (i12 != 25) {
                                    z15 = false;
                                }
                                if (z15) {
                                    hashMap.put(convertToKey, b9.a().b());
                                } else {
                                    throw new IllegalArgumentException("Map values of this type are not supported: ".concat(FlexBuffers.f.class.getSimpleName()));
                                }
                            }
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public void checkMapKeyType(Object obj) {
        if (obj instanceof String) {
        } else {
            throw new IllegalArgumentException("Map keys must be String");
        }
    }

    public boolean shouldRestoreAsLong(FlexBuffers.f fVar) {
        try {
            Field declaredField = fVar.getClass().getDeclaredField("parentWidth");
            declaredField.setAccessible(true);
            if (((Integer) declaredField.get(fVar)).intValue() == 8) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            throw new RuntimeException("FlexMapConverter could not determine FlexBuffers integer bit width.", e10);
        }
    }

    @Override // io.objectbox.converter.PropertyConverter
    public byte[] convertToDatabaseValue(Object obj) {
        if (obj == null) {
            return null;
        }
        AtomicReference<a> atomicReference = cachedBuilder;
        a andSet = atomicReference.getAndSet(null);
        if (andSet == null) {
            andSet = new a(new up.a(512), 3);
        }
        addValue(andSet, obj);
        ByteBuffer d5 = andSet.d();
        byte[] bArr = new byte[d5.limit()];
        d5.get(bArr);
        if (d5.limit() <= 262144) {
            ((up.a) andSet.f17392a).f32769b = 0;
            andSet.f17393b.clear();
            andSet.f17394c.clear();
            andSet.f17395d.clear();
            atomicReference.getAndSet(andSet);
        }
        return bArr;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public Object convertToEntityProperty(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        up.a aVar = new up.a(bArr, bArr.length);
        int i10 = aVar.f32769b - 1;
        byte[] bArr2 = aVar.f32768a;
        byte b9 = bArr2[i10];
        int i11 = i10 - 1;
        FlexBuffers.f fVar = new FlexBuffers.f(aVar, i11 - b9, b9, bArr2[i11] & 255);
        int i12 = fVar.f17388e;
        if (i12 == 9) {
            return buildMap(fVar.f());
        }
        if (fVar.j()) {
            return buildList(fVar.i());
        }
        if (i12 == 5) {
            return fVar.g();
        }
        if (i12 == 26) {
            return Boolean.valueOf(fVar.b());
        }
        if (i12 == 1 || i12 == 6) {
            if (shouldRestoreAsLong(fVar)) {
                return Long.valueOf(fVar.e());
            }
            return Integer.valueOf(fVar.d());
        }
        if (i12 == 3 || i12 == 8) {
            return Double.valueOf(fVar.c());
        }
        if (i12 == 25) {
            return fVar.a().b();
        }
        throw new IllegalArgumentException("FlexBuffers type is not supported: " + i12);
    }

    public Object convertToKey(String str) {
        return str;
    }
}
