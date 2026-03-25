# Install required libraries (run once in terminal)
# pip install transformers sentencepiece torch

from transformers import AutoTokenizer, AutoModelForSeq2SeqLM

# Load model
model_name = "ai4bharat/indictrans2-en-indic-1B"

tokenizer = AutoTokenizer.from_pretrained(model_name)
model = AutoModelForSeq2SeqLM.from_pretrained(model_name)


# Translation function
def translate_text(text, src_lang="en", tgt_lang="te"):
    inputs = tokenizer(
        f"<<{tgt_lang}>> {text}",
        return_tensors="pt"
    )

    outputs = model.generate(
        **inputs,
        max_length=256
    )

    translated_text = tokenizer.decode(
        outputs[0],
        skip_special_tokens=True
    )

    return translated_text


# Example usage
text = "Hello, how are you?"
translated = translate_text(text, src_lang="en", tgt_lang="te")

print("Translated Text:", translated)