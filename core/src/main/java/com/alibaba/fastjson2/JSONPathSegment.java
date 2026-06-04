package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderBean;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import static com.alibaba.fastjson2.JSONB.Constants.BC_OBJECT;
import static com.alibaba.fastjson2.JSONB.Constants.BC_OBJECT_END;
import static com.alibaba.fastjson2.JSONReader.EOI;

abstract class JSONPathSegment {

    public abstract void accept(JSONReader jsonReader, JSONPath.Context context);

    public abstract void eval(JSONPath.Context context);

    public boolean contains(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(JSONPath.Context context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCallback(JSONPath.Context context, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInt(JSONPath.Context context, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLong(JSONPath.Context context, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface EvalSegment {
    }

    static final class RandomIndexSegment extends JSONPathSegment {

        public static final RandomIndexSegment INSTANCE = new RandomIndexSegment();

        Random random;

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RangeIndexSegment extends JSONPathSegment {

        final int begin;

        final int end;

        public RangeIndexSegment(int begin, int end) {
            this.begin = begin;
            this.end = end;
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class MultiIndexSegment extends JSONPathSegment {

        final int[] indexes;

        public MultiIndexSegment(int[] indexes) {
            //            Arrays.sort(indexes);
            this.indexes = indexes;
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class MultiNameSegment extends JSONPathSegment {

        final String[] names;

        final long[] nameHashCodes;

        final Set<String> nameSet;

        public MultiNameSegment(String[] names) {
            this.names = names;
            this.nameHashCodes = new long[names.length];
            this.nameSet = new HashSet<>();
            for (int i = 0; i < names.length; i++) {
                nameHashCodes[i] = Fnv.hashCode64(names[i]);
                nameSet.add(names[i]);
            }
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class AllSegment extends JSONPathSegment {

        static final AllSegment INSTANCE = new AllSegment(false);

        static final AllSegment INSTANCE_ARRAY = new AllSegment(true);

        final boolean array;

        AllSegment(boolean array) {
            this.array = array;
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SelfSegment extends JSONPathSegment {

        static final SelfSegment INSTANCE = new SelfSegment();

        private SelfSegment() {
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RootSegment extends JSONPathSegment {

        static final RootSegment INSTANCE = new RootSegment();

        private RootSegment() {
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class CycleNameSegment extends JSONPathSegment {

        static final long HASH_STAR = Fnv.hashCode64("*");

        static final long HASH_EMPTY = Fnv.hashCode64("");

        final String name;

        final long nameHashCode;

        public CycleNameSegment(String name, long nameHashCode) {
            this.name = name;
            this.nameHashCode = nameHashCode;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean shouldRecursive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        class MapLoop implements BiConsumer, Consumer {

            final JSONPath.Context context;

            final List values;

            public MapLoop(JSONPath.Context context, List values) {
                this.context = context;
                this.values = values;
            }

            @Override
            public void accept(Object key, Object value) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void accept(Object value) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        class MapRecursive implements Consumer {

            static final int maxLevel = 2048;

            final JSONPath.Context context;

            final List values;

            final int level;

            public MapRecursive(JSONPath.Context context, List values, int level) {
                this.context = context;
                this.values = values;
                this.level = level;
            }

            @Override
            public void accept(Object value) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private void recursive(Object value, List values, int level) {
                if (level >= maxLevel) {
                    throw new JSONException("level too large");
                } else {
                    if (value instanceof Map) {
                        Collection collection = ((Map) value).values();
                        if (nameHashCode == HASH_STAR) {
                            values.addAll(collection);
                        } else if (nameHashCode == HASH_EMPTY) {
                            values.add(value);
                        }
                        collection.forEach(this);
                    } else if (value instanceof Collection) {
                        Collection collection = (Collection) value;
                        if (nameHashCode == HASH_STAR) {
                            values.addAll(collection);
                        } else if (nameHashCode == HASH_EMPTY) {
                            values.add(value);
                        }
                        collection.forEach(this);
                    } else if (value != null) {
                        ObjectWriter<?> objectWriter = context.path.getWriterContext().getObjectWriter(value.getClass());
                        if (objectWriter instanceof ObjectWriterAdapter) {
                            ObjectWriterAdapter writerAdapter = (ObjectWriterAdapter) objectWriter;
                            final List<FieldWriter> fieldWriters = writerAdapter.getFieldWriters();
                            Object temp = fieldWriters == null || fieldWriters.isEmpty() ? // JDK 8+ 只要不 add()，不会初始化内部数组
                            new ArrayList<>() : fieldWriters.stream().filter(Objects::nonNull).map(v -> v.getFieldValue(value)).collect(Collectors.toList());
                            recursive(temp, values, level + 1);
                        }
                    }
                }
            }
        }

        class LoopRemove {

            final JSONPath.Context context;

            public LoopRemove(JSONPath.Context context) {
                this.context = context;
            }

            public void accept(Object object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        class LoopSet {

            final JSONPath.Context context;

            final Object value;

            public LoopSet(JSONPath.Context context, Object value) {
                this.context = context;
                this.value = value;
            }

            public void accept(Object object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        class LoopCallback {

            final JSONPath.Context context;

            final BiFunction callback;

            public LoopCallback(JSONPath.Context context, BiFunction callback) {
                this.context = context;
                this.callback = callback;
            }

            public void accept(Object object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void accept(JSONReader jsonReader, JSONPath.Context context, List<Object> values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class MinSegment extends JSONPathSegment implements EvalSegment {

        static final MinSegment INSTANCE = new MinSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class MaxSegment extends JSONPathSegment implements EvalSegment {

        static final MaxSegment INSTANCE = new MaxSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SumSegment extends JSONPathSegment implements EvalSegment {

        static final SumSegment INSTANCE = new SumSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Number add(Number a, Number b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class LengthSegment extends JSONPathSegment implements EvalSegment {

        static final LengthSegment INSTANCE = new LengthSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ValuesSegment extends JSONPathSegment implements EvalSegment {

        static final ValuesSegment INSTANCE = new ValuesSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class KeysSegment extends JSONPathSegment implements EvalSegment {

        static final KeysSegment INSTANCE = new KeysSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class EntrySetSegment extends JSONPathSegment implements EvalSegment {

        static final EntrySetSegment INSTANCE = new EntrySetSegment();

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
