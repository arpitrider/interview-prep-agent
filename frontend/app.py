import os
import requests
import streamlit as st

API_URL = os.getenv("API_URL", "http://localhost:8082")

st.set_page_config(page_title="Interview Prep Agent", layout="centered")

st.title("Interview Prep Agent")
st.write("Run a mock interview and get quick feedback.")

role = st.text_input("Role", "backend")
level = st.text_input("Level", "L5")
answer = st.text_area("Your answer", "Describe a time you improved system performance.")

if st.button("Run mock"):
    payload = {"role": role, "level": level, "answer": answer}
    try:
        resp = requests.post(f"{API_URL}/api/sessions/mock", json=payload, timeout=10)
        resp.raise_for_status()
        data = resp.json()
        st.subheader("Feedback")
        st.write(data.get("feedback"))
        st.metric("Score", data.get("score"))
        st.subheader("Next question")
        st.write(data.get("nextQuestion"))
    except Exception as exc:
        st.error(f"Request failed: {exc}")
